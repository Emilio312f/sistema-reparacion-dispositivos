import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, BehaviorSubject, throwError } from 'rxjs';
import { map, catchError, tap } from 'rxjs/operators';
import { jwtDecode } from 'jwt-decode';
import { API_CONFIG, TOKEN_CONFIG } from '../config/api.config';
import {
    LoginRequest,
    RegisterRequest,
    AuthResponse,
    UserResponse,
    User,
    UserRole,
    ApiResponse
} from '../models';

interface JwtPayload {
    sub: string;
    roles: string[];
    iat: number;
    exp: number;
}

@Injectable({
    providedIn: 'root'
})
export class AuthService {
    private currentUserSubject = new BehaviorSubject<User | null>(null);
    public currentUser$ = this.currentUserSubject.asObservable();

    private isAuthenticatedSubject = new BehaviorSubject<boolean>(false);
    public isAuthenticated$ = this.isAuthenticatedSubject.asObservable();

    constructor(private http: HttpClient) {
        this.loadUserFromStorage();
    }

    /**
     * Inicia sesión con credenciales
     */
    login(credentials: LoginRequest): Observable<AuthResponse> {
        return this.http.post<AuthResponse>(
            `${API_CONFIG.BASE_URL}${API_CONFIG.ENDPOINTS.AUTH.LOGIN}`,
            credentials
        ).pipe(
            tap(response => {
                this.setSession(response);
            }),
            catchError(this.handleError)
        );
    }

    /**
     * Registra un nuevo usuario
     */
    register(userData: RegisterRequest): Observable<AuthResponse> {
        return this.http.post<AuthResponse>(
            `${API_CONFIG.BASE_URL}${API_CONFIG.ENDPOINTS.AUTH.REGISTER}`,
            userData
        ).pipe(
            tap(response => {
                this.setSession(response);
            }),
            catchError(this.handleError)
        );
    }

    /**
     * Cierra sesión
     */
    logout(): void {
        this.clearSession();
    }

    /**
     * Refresca el token de acceso
     */
    refreshToken(): Observable<AuthResponse> {
        const refreshToken = this.getRefreshToken();

        if (!refreshToken) {
            return throwError(() => new Error('No refresh token available'));
        }

        return this.http.post<AuthResponse>(
            `${API_CONFIG.BASE_URL}${API_CONFIG.ENDPOINTS.AUTH.REFRESH}`,
            { refreshToken }
        ).pipe(
            tap(response => {
                this.setSession(response);
            }),
            catchError(error => {
                this.logout();
                return throwError(() => error);
            })
        );
    }

    /**
     * Obtiene el perfil del usuario actual
     */
    getProfile(): Observable<UserResponse> {
        return this.http.get<UserResponse>(
            `${API_CONFIG.BASE_URL}${API_CONFIG.ENDPOINTS.USERS.PROFILE}`
        ).pipe(
            catchError(this.handleError)
        );
    }

    /**
     * Actualiza el perfil del usuario
     */
    updateProfile(userData: Partial<UserResponse>): Observable<UserResponse> {
        return this.http.put<UserResponse>(
            `${API_CONFIG.BASE_URL}${API_CONFIG.ENDPOINTS.USERS.UPDATE_PROFILE}`,
            userData
        ).pipe(
            tap(user => {
                const currentUser = this.currentUserSubject.value;
                if (currentUser) {
                    this.currentUserSubject.next({ ...currentUser, ...user });
                    this.saveUserToStorage({ ...currentUser, ...user });
                }
            }),
            catchError(this.handleError)
        );
    }

    /**
     * Verifica si el usuario está autenticado
     */
    isAuthenticated(): boolean {
        const token = this.getAccessToken();
        return token ? !this.isTokenExpired(token) : false;
    }

    /**
     * Obtiene el usuario actual
     */
    getCurrentUser(): User | null {
        return this.currentUserSubject.value;
    }

    /**
     * Verifica si el usuario tiene un rol específico
     */
    hasRole(role: UserRole): boolean {
        const user = this.getCurrentUser();
        return user ? user.role === role : false;
    }

    /**
     * Verifica si el usuario es administrador
     */
    isAdmin(): boolean {
        return this.hasRole(UserRole.ADMIN);
    }

    /**
     * Verifica si el usuario es técnico
     */
    isTechnician(): boolean {
        return this.hasRole(UserRole.TECHNICIAN);
    }

    /**
     * Verifica si el usuario es cliente
     */
    isClient(): boolean {
        return this.hasRole(UserRole.CLIENT);
    }

    /**
     * Obtiene el token de acceso
     */
    getAccessToken(): string | null {
        return localStorage.getItem(TOKEN_CONFIG.ACCESS_TOKEN_KEY);
    }

    /**
     * Obtiene el token de refresco
     */
    getRefreshToken(): string | null {
        return localStorage.getItem(TOKEN_CONFIG.REFRESH_TOKEN_KEY);
    }

    /**
     * Establece la sesión del usuario
     */
    private setSession(authResponse: AuthResponse): void {
        localStorage.setItem(TOKEN_CONFIG.ACCESS_TOKEN_KEY, authResponse.accessToken);
        localStorage.setItem(TOKEN_CONFIG.REFRESH_TOKEN_KEY, authResponse.refreshToken);

        const user: User = {
            ...authResponse.user,
            createdAt: new Date(),
            updatedAt: new Date()
        };

        this.saveUserToStorage(user);
        this.currentUserSubject.next(user);
        this.isAuthenticatedSubject.next(true);
    }

    /**
     * Limpia la sesión del usuario
     */
    private clearSession(): void {
        localStorage.removeItem(TOKEN_CONFIG.ACCESS_TOKEN_KEY);
        localStorage.removeItem(TOKEN_CONFIG.REFRESH_TOKEN_KEY);
        localStorage.removeItem(TOKEN_CONFIG.USER_DATA_KEY);

        this.currentUserSubject.next(null);
        this.isAuthenticatedSubject.next(false);
    }

    /**
     * Guarda el usuario en localStorage
     */
    private saveUserToStorage(user: User): void {
        localStorage.setItem(TOKEN_CONFIG.USER_DATA_KEY, JSON.stringify(user));
    }

    /**
     * Carga el usuario desde localStorage
     */
    private loadUserFromStorage(): void {
        const token = this.getAccessToken();
        const userJson = localStorage.getItem(TOKEN_CONFIG.USER_DATA_KEY);

        if (token && userJson && !this.isTokenExpired(token)) {
            try {
                const user: User = JSON.parse(userJson);
                this.currentUserSubject.next(user);
                this.isAuthenticatedSubject.next(true);
            } catch (error) {
                console.error('Error parsing user data from storage:', error);
                this.clearSession();
            }
        } else {
            this.clearSession();
        }
    }

    /**
     * Verifica si el token ha expirado
     */
    private isTokenExpired(token: string): boolean {
        try {
            const decoded: JwtPayload = jwtDecode(token);
            const currentTime = Math.floor(Date.now() / 1000);
            return decoded.exp < currentTime;
        } catch (error) {
            console.error('Error decoding token:', error);
            return true;
        }
    }

    /**
     * Maneja errores de las peticiones HTTP
     */
    private handleError = (error: any): Observable<never> => {
        let errorMessage = 'Ha ocurrido un error inesperado';

        if (error.error) {
            if (typeof error.error === 'string') {
                errorMessage = error.error;
            } else if (error.error.message) {
                errorMessage = error.error.message;
            } else if (error.error.errors && error.error.errors.length > 0) {
                errorMessage = error.error.errors.join(', ');
            }
        } else if (error.message) {
            errorMessage = error.message;
        }

        console.error('Auth Service Error:', error);
        return throwError(() => new Error(errorMessage));
    };
}