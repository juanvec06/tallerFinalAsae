import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterOutlet } from '@angular/router';
import { HeaderComponent } from './header/header.component';
import { FooterComponent } from './footer/footer.component';
import { ClientesWrapperComponent } from './clientes-wrapper/clientes-wrapper.component';
import { EstadisticasWrapperComponent } from './estadisticas-wrapper/estadisticas-wrapper.component';
import { RegistrarClienteWrapperComponent } from './registrar-cliente-wrapper/registrar-cliente-wrapper.component';
import { LoginComponent } from './login/login.component';
import { AuthService } from './auth/auth.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    CommonModule,
    RouterOutlet,
    RouterLink,
    HeaderComponent,
    FooterComponent,
    ClientesWrapperComponent,
    EstadisticasWrapperComponent,
    RegistrarClienteWrapperComponent,
    LoginComponent
  ],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'shell';
  mostrarLogin = false;

  constructor(public authService: AuthService) {}

  abrirLogin(): void {
    this.mostrarLogin = true;
  }

  cerrarLogin(): void {
    this.mostrarLogin = false;
  }

  logout(): void {
    this.authService.logout();
  }
}
