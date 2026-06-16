import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { loadRemoteModule } from '@angular-architects/native-federation';
import { Cliente } from './modelos/cliente';
import { ClienteService } from './servicios/cliente.service';

@Component({
  selector: 'app-clientes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './clientes.component.html',
  styleUrl: './clientes.component.css'
})
export class ClientesComponent implements OnInit {
  clientes: Cliente[] = [];
  error: string | null = null;

  constructor(private objClientes: ClienteService) {}

  ngOnInit(): void {
    this.objClientes.getClientes().subscribe({
      next: (clientes) => {
        this.clientes = clientes;
        this.error = null;
        try {
          loadRemoteModule({
            remoteEntry: 'http://localhost:4200/remoteEntry.json',
            exposedModule: './EventBusService'
          }).then(m => {
            m.eventBusService.publicar(this.clientes.length);
          });
        } catch (e) {
          console.warn('No se pudo conectar al EventBus del shell', e);
        }
      },
      error: (err) => {
        this.error = err.message || 'Error al cargar clientes';
      }
    });
  }
}
