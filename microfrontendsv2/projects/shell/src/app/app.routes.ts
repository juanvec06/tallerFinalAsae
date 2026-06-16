import { Routes } from '@angular/router';
import { loadRemoteModule } from '@angular-architects/native-federation';

export const routes: Routes = [
  {
    path: 'listarClientes',
    loadComponent: () =>
      loadRemoteModule({
        remoteEntry: 'http://localhost:4201/remoteEntry.json',
        exposedModule: './Component'
      }).then(m => m.AppComponent)
  },
  {
    path: 'clientes',
    loadComponent: () =>
      loadRemoteModule({
        remoteEntry: 'http://localhost:4201/remoteEntry.json',
        exposedModule: './ClientesComponent'
      }).then(m => m.ClientesComponent)
  },
  {
    path: 'registrarClientes',
    loadComponent: () =>
      loadRemoteModule({
        remoteEntry: 'http://localhost:4203/remoteEntry.json',
        exposedModule: './FormComponent'
      }).then(m => m.FormComponent)
  }
];
