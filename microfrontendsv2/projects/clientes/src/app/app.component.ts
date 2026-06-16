import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { loadRemoteModule } from '@angular-architects/native-federation';
import { ClienteService } from './servicios/cliente.service';
import { Cliente } from './modelos/cliente';
import { ClientesComponent } from './clientes/clientes.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, ClientesComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  title = 'clientes';
  clientes: Cliente[] = [];

  constructor(private clienteService: ClienteService) {}

  async ngOnInit() {
    this.clienteService.getClientes().subscribe(async (data) => {
      this.clientes = data;
      const m = await loadRemoteModule({
        remoteEntry: 'http://localhost:4200/remoteEntry.json',
        exposedModule: './EventBusService'
      });
      m.eventBusService.publicar(this.clientes.length);
    });
  }
}
