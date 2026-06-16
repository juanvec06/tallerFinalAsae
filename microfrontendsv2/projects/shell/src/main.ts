import { initFederation } from '@angular-architects/native-federation';

initFederation({
  'clientes': 'http://localhost:0/remoteEntry.json'
})
  .catch(err => console.error(err))
  .then(_ => import('./bootstrap'))
  .catch(err => console.error(err));
