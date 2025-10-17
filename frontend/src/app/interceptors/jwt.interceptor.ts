import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpRequest, HttpHandler, HttpEvent, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, switchMap } from 'rxjs/operators';
import { AuthService } from '../services/auth.service';
import { TOKEN_CONFIG } from '../config/api.config';

@Injectable()
export class JwtInterceptor implements HttpInterceptor {

  constructor(private authService: AuthService) {}

  intercept(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    // Obtener el token de acceso
    const accessToken = this.authService.getAccessToken();
    
    // Clonar la petición y añadir el token si está disponible
    if (accessToken && !this.isAuthRequest(request)) {
      request = this.addToken(request, accessToken);
    }

    return next.handle(request).pipe(
      catchError((error: HttpErrorResponse) => {
        // Si el error es 401 (Unauthorized), intentar refrescar el token
        if (error.status === 401 && !this.isAuthRequest(request)) {
          return this.handle401Error(request, next);
        }
        
        return throwError(() => error);
      })
    );
  }

  /**
   * Añade el token JWT a la petición
   */
  private addToken(request: HttpRequest<any>, token: string): HttpRequest<any> {
    return request.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
  }

  /**
   * Verifica si la petición es de autenticación
   */
  private isAuthRequest(request: HttpRequest<any>): boolean {
    return request.url.includes('/auth/signin') || 
           request.url.includes('/auth/signup') || 
           request.url.includes('/auth/refresh');
  }

  /**
   * Maneja errores 401 intentando refrescar el token
   */
  private handle401Error(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    const refreshToken = this.authService.getRefreshToken();
    
    if (!refreshToken) {
      // No hay refresh token, hacer logout
      this.authService.logout();
      return throwError(() => new Error('Session expired. Please login again.'));
    }

    // Intentar refrescar el token
    return this.authService.refreshToken().pipe(
      switchMap(() => {
        // Token refrescado exitosamente, reintentar la petición original
        const newAccessToken = this.authService.getAccessToken();
        if (newAccessToken) {
          const newRequest = this.addToken(request, newAccessToken);
          return next.handle(newRequest);
        }
        
        // No se pudo obtener el nuevo token
        this.authService.logout();
        return throwError(() => new Error('Failed to refresh token'));
      }),
      catchError((error) => {
        // Error al refrescar el token
        this.authService.logout();
        return throwError(() => error);
      })
    );
  }
}