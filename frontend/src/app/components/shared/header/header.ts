import { Component, OnInit, OnDestroy, HostListener } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, Router } from '@angular/router';
import { AuthService } from '../../../services/auth.service';
import { NavigationService } from '../../../services/navigation.service';
import { User } from '../../../models';
import { Subject, takeUntil } from 'rxjs';

@Component({
  selector: 'app-header',
  imports: [CommonModule, RouterLink],
  templateUrl: './header.html',
  styleUrl: './header.scss'
})
export class Header implements OnInit, OnDestroy {
  isAuthenticated = false;
  currentUser: User | null = null;
  isMenuOpen = false;
  isDropdownOpen = false;
  currentSection = 'inicio';
  private destroy$ = new Subject<void>();

  constructor(
    private authService: AuthService,
    private navigationService: NavigationService,
    private router: Router
  ) { }

  ngOnInit(): void {
    // Suscribirse al estado de autenticación
    this.authService.isAuthenticated$
      .pipe(takeUntil(this.destroy$))
      .subscribe(isAuth => {
        this.isAuthenticated = isAuth;
      });

    // Suscribirse al usuario actual
    this.authService.currentUser$
      .pipe(takeUntil(this.destroy$))
      .subscribe(user => {
        this.currentUser = user;
      });

    // Suscribirse a la sección actual
    this.navigationService.currentSection$
      .pipe(takeUntil(this.destroy$))
      .subscribe(section => {
        this.currentSection = section;
      });

    // Detectar sección actual al cargar
    setTimeout(() => {
      this.navigationService.detectCurrentSection();
    }, 100);
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  toggleMenu(): void {
    this.isMenuOpen = !this.isMenuOpen;
  }

  closeMenu(): void {
    this.isMenuOpen = false;
    this.isDropdownOpen = false; // También cerrar el dropdown
  }

  toggleDropdown(): void {
    this.isDropdownOpen = !this.isDropdownOpen;
  }

  closeDropdown(): void {
    this.isDropdownOpen = false;
  }

  @HostListener('document:click', ['$event'])
  onDocumentClick(event: Event): void {
    const target = event.target as HTMLElement;
    const userMenu = target.closest('.user-menu');

    // Si el clic no fue dentro del menú de usuario, cerrar el dropdown
    if (!userMenu && this.isDropdownOpen) {
      this.closeDropdown();
    }
  }

  @HostListener('window:scroll', [])
  onWindowScroll(): void {
    // Detectar la sección actual mientras se hace scroll
    this.navigationService.detectCurrentSection();
  }

  navigateToSection(section: string): void {
    this.navigationService.scrollToSection(section);
    this.closeMenu();
  }

  isCurrentSection(section: string): boolean {
    return this.currentSection === section;
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/']);
    this.closeMenu();
    this.closeDropdown();
  }

  navigateToDashboard(): void {
    if (this.currentUser) {
      switch (this.currentUser.role) {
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
    this.closeMenu();
    this.closeDropdown();
  }

  getUserDisplayName(): string {
    return this.currentUser ? `${this.currentUser.firstName} ${this.currentUser.lastName}` : '';
  }

  getRoleDisplayName(): string {
    if (!this.currentUser) return '';

    const roleNames: { [key: string]: string } = {
      'CLIENT': 'Cliente',
      'TECHNICIAN': 'Técnico',
      'ADMIN': 'Administrador'
    };

    return roleNames[this.currentUser.role] || this.currentUser.role;
  }
}
