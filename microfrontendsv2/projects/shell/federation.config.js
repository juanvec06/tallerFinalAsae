const { withNativeFederation, shareAll } = require('@angular-architects/native-federation/config');

module.exports = withNativeFederation({

  name: 'shell',

  exposes: {
    './EventBusService': './projects/shell/src/app/services/event-bus.service.ts',
  },

  shared: {
    ...shareAll({ singleton: true, strictVersion: true, requiredVersion: 'auto' }),
  },

  remotes: {
    clientes: "http://localhost:4201/remoteEntry.json",
    estadisticas: "http://localhost:4202/remoteEntry.json",
    registrarCliente: "http://localhost:4203/remoteEntry.json",
  },

  skip: [
    'rxjs/ajax',
    'rxjs/fetch',
    'rxjs/testing',
    'rxjs/webSocket',
    // Add further packages you don't need at runtime
  ]
  
});
