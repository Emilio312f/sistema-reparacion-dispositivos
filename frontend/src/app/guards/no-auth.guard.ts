import { Injectable } from '@angular/core';
import { CanActivate, Router } from '@angular/router';
import { Observable, map, take } from 'rxjs';
import { AuthService } from '../services/auth.service';

@Injectable({
    providedIn: 'root'
})
export class NoAuthGuard implements CanActivate {

    constructor(
        private authService: AuthService,
        private router: Router
    ) { }

    canActivate(): Observable<boolean> | Promise<boolean> | boolean {
        return this.authService.isAuthenticated$.pipe(
            take(1),
            map(isAuthenticated => {
                if (isAuthenticated) {
                    // Si está autenticado, redirigir al dashboard apropiado
                    const user = this.authService.getCurrentUser();
                    if (user) {
                        this.redirectBasedOnRole(user.role);
                    } else {
                        this.router.navigate(['/']);
                    }
                    return false;
                }
                return true; // Permitir acceso a rutas públicas
            })
        );
    }

    private redirectBasedOnRole(role: string): void {
        switch (role) {
            case 'ADMIN':
                this.router.navigate(['/admin/dashboard']);
                break;
            case 'TECHNICIAN':
                this.router.navigate(['/technician/dashboard']);
                break;
            case 'CLIENT':
                this.router.navigate(['/client/dashboard']);
                break;
            default:
                this.router.navigate(['/']);
                break;
        }
    }
}