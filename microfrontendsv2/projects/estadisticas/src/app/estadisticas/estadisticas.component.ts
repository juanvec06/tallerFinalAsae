import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { loadRemoteModule } from '@angular-architects/native-federation';

@Component({
  selector: 'app-estadisticas',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './estadisticas.component.html',
  styleUrl: './estadisticas.component.css'
})
export class EstadisticasComponent implements OnInit {
  totalClientes: number = 0;

  async ngOnInit() {
    const m = await loadRemoteModule({
      remoteEntry: 'http://localhost:4200/remoteEntry.json',
      exposedModule: './EventBusService'
    });
    m.eventBusService.totalClientes$.subscribe((total: number) => {
      this.totalClientes = total;
    });
  }
}
