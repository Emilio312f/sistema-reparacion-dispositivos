import { Injectable } from '@angular/core';
import { CanActivate, Router, ActivatedRouteSnapshot } from '@angular/router';
import { Observable, map, take } from 'rxjs';
import { AuthService } from '../services/auth.service';
import { UserRole } from '../models';

@Injectable({
    providedIn: 'root'
})
export class RoleGuard implements CanActivate {

    constructor(
        private authService: AuthService,
        private router: Router
    ) { }

    canActivate(route: ActivatedRouteSnapshot): Observable<boolean> | Promise<boolean> | boolean {
        const expectedRoles: UserRole[] = route.data['roles'] || [];

        if (expectedRoles.length === 0) {
            return true; // No se requieren roles específicos
        }

        return this.authService.currentUser$.pipe(
            take(1),
            map(user => {
                if (!user) {
                    this.router.navigate(['/auth/login']);
                    return false;
                }

                const hasRole = expectedRoles.includes(user.role);

                if (!hasRole) {
                    // Redirigir según el rol del usuario
                    this.redirectBasedOnRole(user.role);
                    return false;
                }

                return true;
            })
        );
    }

    private redirectBasedOnRole(role: UserRole): void {
        switch (role) {
            case UserRole.ADMIN:
                this.router.navigate(['/admin/dashboard']);
                break;
            case UserRole.TECHNICIAN:
                this.router.navigate(['/technician/dashboard']);
                break;
            case UserRole.CLIENT:
                this.router.navigate(['/client/dashboard']);
                break;
            default:
                this.router.navigate(['/']);
                break;
        }
    }
}