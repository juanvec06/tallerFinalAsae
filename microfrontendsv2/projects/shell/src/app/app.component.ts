import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { HeaderComponent } from './header/header.component';
import { FooterComponent } from './footer/footer.component';
import { ClientesWrapperComponent } from './clientes-wrapper/clientes-wrapper.component';
import { EstadisticasWrapperComponent } from './estadisticas-wrapper/estadisticas-wrapper.component';
import { RegistrarClienteWrapperComponent } from './registrar-cliente-wrapper/registrar-cliente-wrapper.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    RouterOutlet,
    RouterLink,
    HeaderComponent,
    FooterComponent,
    ClientesWrapperComponent,
    EstadisticasWrapperComponent,
    RegistrarClienteWrapperComponent
  ],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'shell';
}
