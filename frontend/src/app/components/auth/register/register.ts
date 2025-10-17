import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../../services/auth.service';
import { RegisterRequest, UserRole } from '../../../models';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-register',
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.scss'
})
export class Register implements OnInit {
  registerForm!: FormGroup;
  isLoading = false;
  // Solo Cliente y Técnico - no incluimos ADMIN
  roles = [UserRole.CLIENT, UserRole.TECHNICIAN];

  constructor(
    private formBuilder: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.initializeForm();
  }

  private initializeForm(): void {
    this.registerForm = this.formBuilder.group({
      username: ['', [Validators.required, Validators.minLength(3), Validators.maxLength(20)]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      confirmPassword: ['', [Validators.required]],
      firstName: ['', [Validators.required, Validators.minLength(2)]],
      lastName: ['', [Validators.required, Validators.minLength(2)]],
      phone: ['', [Validators.pattern(/^\+?[1-9]\d{1,14}$/)]],
      role: [UserRole.CLIENT, [Validators.required]] // Cliente por defecto
    }, {
      validators: this.passwordMatchValidator
    });
  }

  private passwordMatchValidator(form: FormGroup) {
    const password = form.get('password');
    const confirmPassword = form.get('confirmPassword');

    if (password && confirmPassword && password.value !== confirmPassword.value) {
      confirmPassword.setErrors({ passwordMismatch: true });
      return { passwordMismatch: true };
    }

    if (confirmPassword?.hasError('passwordMismatch')) {
      delete confirmPassword.errors!['passwordMismatch'];
      if (Object.keys(confirmPassword.errors!).length === 0) {
        confirmPassword.setErrors(null);
      }
    }

    return null;
  }

  onSubmit(): void {
    if (this.registerForm.invalid) {
      this.markFormGroupTouched();
      return;
    }

    this.isLoading = true;
    const { confirmPassword, ...registerData } = this.registerForm.value;
    const registrationRequest: RegisterRequest = registerData;

    this.authService.register(registrationRequest).subscribe({
      next: (response) => {
        this.isLoading = false;

        Swal.fire({
          title: '¡Registro Exitoso!',
          text: `Bienvenido, ${response.user.firstName}`,
          icon: 'success',
          timer: 2000,
          showConfirmButton: false
        });

        // Redirigir según el rol del usuario
        this.redirectBasedOnRole(response.user.role);
      },
      error: (error) => {
        this.isLoading = false;

        Swal.fire({
          title: 'Error en el Registro',
          text: error.message || 'Ha ocurrido un error durante el registro',
          icon: 'error',
          confirmButtonText: 'Intentar de nuevo'
        });
      }
    });
  }

  private redirectBasedOnRole(role: string): void {
    switch (role) {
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

  private markFormGroupTouched(): void {
    Object.keys(this.registerForm.controls).forEach(key => {
      const control = this.registerForm.get(key);
      control?.markAsTouched();
    });
  }

  // Helper methods para las validaciones
  isFieldInvalid(fieldName: string): boolean {
    const field = this.registerForm.get(fieldName);
    return field ? field.invalid && (field.dirty || field.touched) : false;
  }

  getFieldError(fieldName: string): string {
    const field = this.registerForm.get(fieldName);
    if (field?.errors) {
      if (field.errors['required']) {
        return `${this.getFieldDisplayName(fieldName)} es requerido`;
      }
      if (field.errors['email']) {
        return 'Ingresa un email válido';
      }
      if (field.errors['minlength']) {
        return `${this.getFieldDisplayName(fieldName)} debe tener al menos ${field.errors['minlength'].requiredLength} caracteres`;
      }
      if (field.errors['maxlength']) {
        return `${this.getFieldDisplayName(fieldName)} no puede tener más de ${field.errors['maxlength'].requiredLength} caracteres`;
      }
      if (field.errors['pattern']) {
        return 'Formato de teléfono inválido';
      }
      if (field.errors['passwordMismatch']) {
        return 'Las contraseñas no coinciden';
      }
    }
    return '';
  }

  private getFieldDisplayName(fieldName: string): string {
    const displayNames: { [key: string]: string } = {
      'username': 'Usuario',
      'email': 'Email',
      'password': 'Contraseña',
      'confirmPassword': 'Confirmar Contraseña',
      'firstName': 'Nombre',
      'lastName': 'Apellido',
      'phone': 'Teléfono',
      'role': 'Rol'
    };
    return displayNames[fieldName] || fieldName;
  }

  getRoleDisplayName(role: UserRole): string {
    const roleNames: { [key in UserRole]: string } = {
      [UserRole.CLIENT]: 'Cliente',
      [UserRole.TECHNICIAN]: 'Técnico',
      [UserRole.ADMIN]: 'Administrador'
    };
    return roleNames[role];
  }
}