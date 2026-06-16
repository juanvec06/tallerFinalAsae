import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators, AbstractControl, ValidationErrors } from '@angular/forms';
import { Router } from '@angular/router';
import { Observable, of } from 'rxjs';
import { map, debounceTime, distinctUntilChanged, switchMap, catchError } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { ClienteService } from './servicios/cliente.service';

@Component({
  selector: 'app-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './form.component.html',
  styleUrl: './form.component.css'
})
export class FormComponent implements OnInit {
  formulario: FormGroup;
  submitted = false;
  errores: any = {};

  constructor(
    private fb: FormBuilder,
    private clienteService: ClienteService,
    private router: Router
  ) {
    this.formulario = this.fb.group({
      nombre: ['', [Validators.required, Validators.minLength(2), Validators.maxLength(50)]],
      apellido: ['', [Validators.required, Validators.minLength(2), Validators.maxLength(50)]],
      email: ['', [Validators.required, Validators.email]],
      codigoUnico: ['', {
        validators: [Validators.required, Validators.minLength(3), Validators.maxLength(20)],
        asyncValidators: [this.codigoUnicoValidator.bind(this)],
        updateOn: 'blur'
      }]
    });
  }

  ngOnInit(): void {
    this.formulario.get('codigoUnico')?.valueChanges.pipe(
      debounceTime(500),
      distinctUntilChanged(),
      switchMap(codigo => {
        if (!codigo || codigo.length < 3) return of(null);
        return this.clienteService.validarCodigoUnico(codigo).pipe(
          catchError(() => of(null))
        );
      })
    ).subscribe();
  }

  codigoUnicoValidator(control: AbstractControl): Observable<ValidationErrors | null> {
    if (!control.value || control.value.length < 3) return of(null);
    return this.clienteService.validarCodigoUnico(control.value).pipe(
      map(disponible => disponible ? null : { codigoUnicoTomado: true }),
      catchError(() => of(null))
    );
  }

  get f() {
    return this.formulario.controls;
  }

  crearCliente(): void {
    this.submitted = true;
    this.errores = {};
    if (this.formulario.invalid) return;

    this.clienteService.create(this.formulario.value).subscribe({
      next: () => {
        Swal.fire('Nuevo cliente', 'Cliente creado con éxito', 'success');
        this.router.navigate(['/listarClientes']);
      },
      error: (err) => {
        if (err.error && typeof err.error === 'object') {
          this.errores = err.error;
        } else {
          Swal.fire('Error', err.message || 'Error al crear el cliente', 'error');
        }
      }
    });
  }
}
