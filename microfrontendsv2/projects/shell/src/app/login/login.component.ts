import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import Swal from 'sweetalert2';
import { AuthService } from '../auth/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  @Output() cerrar = new EventEmitter<void>();
  @Output() loginExitoso = new EventEmitter<void>();

  form: FormGroup;
  cargando = false;
  mostrarPassword = false;

  constructor(private fb: FormBuilder, private authService: AuthService) {
    this.form = this.fb.group({
      username: ['', [Validators.required]],
      password: ['', [Validators.required]]
    });
  }

  get username() {
    return this.form.get('username');
  }

  get password() {
    return this.form.get('password');
  }

  onSubmit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.cargando = true;
    const { username, password } = this.form.value;

    this.authService.login(username, password).subscribe({
      next: () => {
        this.cargando = false;
        Swal.fire({
          icon: 'success',
          title: '¡Bienvenido!',
          text: `Sesión iniciada como ${username}`,
          confirmButtonColor: '#1d4ed8',
          timer: 1800,
          showConfirmButton: false
        });
        this.loginExitoso.emit();
        this.onCerrar();
      },
      error: (err: Error) => {
        this.cargando = false;
        Swal.fire({
          icon: 'error',
          title: 'No se pudo iniciar sesión',
          text: err.message,
          confirmButtonColor: '#1d4ed8'
        });
      }
    });
  }

  onCerrar(): void {
    this.cerrar.emit();
  }

  togglePassword(): void {
    this.mostrarPassword = !this.mostrarPassword;
  }
}
