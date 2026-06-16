import { Component } from '@angular/core';

@Component({
  selector: 'app-footer',
  standalone: true,
  imports: [],
  templateUrl: './footer.component.html',
  styleUrl: './footer.component.css'
})
export class FooterComponent {
  institucion = 'Universidad del Cauca - Facultad de Ingeniería Electrónica y Telecomunicaciones (FIET)';
  contacto = 'Contacto: distribuidos@unicauca.edu.co';
}
