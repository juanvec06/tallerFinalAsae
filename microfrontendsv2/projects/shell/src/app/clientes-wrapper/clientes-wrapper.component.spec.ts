import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientesWrapperComponent } from './clientes-wrapper.component';

describe('ClientesWrapperComponent', () => {
  let component: ClientesWrapperComponent;
  let fixture: ComponentFixture<ClientesWrapperComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ClientesWrapperComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(ClientesWrapperComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
