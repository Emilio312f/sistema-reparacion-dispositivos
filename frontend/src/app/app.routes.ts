import { Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { NoAuthGuard } from './guards/no-auth.guard';
import { RoleGuard } from './guards/role.guard';
import { UserRole } from './models';

export const routes: Routes = [
    // Rutas públicas (sin autenticación)
    {
        path: '',
        loadComponent: () => import('./components/landing/landing').then(m => m.Landing)
    },

    // Rutas de autenticación
    {
        path: 'auth',
        canActivate: [NoAuthGuard],
        children: [
            {
                path: 'login',
                loadComponent: () => import('./components/auth/login/login').then(m => m.Login)
            },
            {
                path: 'register',
                loadComponent: () => import('./components/auth/register/register').then(m => m.Register)
            },
            {
                path: '',
                redirectTo: 'login',
                pathMatch: 'full'
            }
        ]
    },

    // Rutas temporales para dashboards (se expandirán más tarde)
    {
        path: 'client/dashboard',
        canActivate: [AuthGuard, RoleGuard],
        data: { roles: [UserRole.CLIENT] },
        loadComponent: () => import('./components/auth/login/login').then(m => m.Login) // Temporal
    },
    {
        path: 'technician/dashboard',
        canActivate: [AuthGuard, RoleGuard],
        data: { roles: [UserRole.TECHNICIAN] },
        loadComponent: () => import('./components/auth/login/login').then(m => m.Login) // Temporal
    },
    {
        path: 'admin/dashboard',
        canActivate: [AuthGuard, RoleGuard],
        data: { roles: [UserRole.ADMIN] },
        loadComponent: () => import('./components/auth/login/login').then(m => m.Login) // Temporal
    },

    // Ruta para rutas no encontradas
    {
        path: '**',
        redirectTo: '/'
    }
];