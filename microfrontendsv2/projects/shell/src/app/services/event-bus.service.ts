import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class EventBusService {
  private totalClientes = new BehaviorSubject<number>(0);
  totalClientes$ = this.totalClientes.asObservable();

  publicar(valor: number) {
    this.totalClientes.next(valor);
  }
}

export const eventBusService = new EventBusService();
