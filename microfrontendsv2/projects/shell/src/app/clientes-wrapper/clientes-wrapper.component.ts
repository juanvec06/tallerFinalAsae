import { Component, OnInit, ViewChild, ViewContainerRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { loadRemoteModule } from '@angular-architects/native-federation';

@Component({
  selector: 'app-clientes-wrapper',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './clientes-wrapper.component.html',
  styleUrl: './clientes-wrapper.component.css'
})
export class ClientesWrapperComponent implements OnInit {
  @ViewChild('container', { read: ViewContainerRef }) container!: ViewContainerRef;

  async ngOnInit() {
    const m = await loadRemoteModule({
      remoteEntry: 'http://localhost:4201/remoteEntry.json',
      exposedModule: './Component'
    });
    this.container.createComponent(m.AppComponent);
  }
}
