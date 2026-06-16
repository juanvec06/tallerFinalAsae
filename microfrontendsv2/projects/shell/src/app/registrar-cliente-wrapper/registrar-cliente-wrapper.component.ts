import { Component, OnInit, ViewChild, ViewContainerRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { loadRemoteModule } from '@angular-architects/native-federation';

@Component({
  selector: 'app-registrar-cliente-wrapper',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './registrar-cliente-wrapper.component.html',
  styleUrl: './registrar-cliente-wrapper.component.css'
})
export class RegistrarClienteWrapperComponent implements OnInit {
  @ViewChild('container', { read: ViewContainerRef }) container!: ViewContainerRef;

  async ngOnInit() {
    const m = await loadRemoteModule({
      remoteEntry: 'http://localhost:4203/remoteEntry.json',
      exposedModule: './FormComponent'
    });
    this.container.createComponent(m.FormComponent);
  }
}
