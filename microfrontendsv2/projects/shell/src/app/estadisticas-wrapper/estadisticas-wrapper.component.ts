import { Component, OnInit, ViewChild, ViewContainerRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { loadRemoteModule } from '@angular-architects/native-federation';

@Component({
  selector: 'app-estadisticas-wrapper',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './estadisticas-wrapper.component.html',
  styleUrl: './estadisticas-wrapper.component.css'
})
export class EstadisticasWrapperComponent implements OnInit {
  @ViewChild('container', { read: ViewContainerRef }) container!: ViewContainerRef;

  async ngOnInit() {
    const m = await loadRemoteModule({
      remoteEntry: 'http://localhost:4202/remoteEntry.json',
      exposedModule: './EstadisticasComponent'
    });
    this.container.createComponent(m.EstadisticasComponent);
  }
}
