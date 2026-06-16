import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RegistrarClienteWrapperComponent } from './registrar-cliente-wrapper.component';

describe('RegistrarClienteWrapperComponent', () => {
  let component: RegistrarClienteWrapperComponent;
  let fixture: ComponentFixture<RegistrarClienteWrapperComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RegistrarClienteWrapperComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(RegistrarClienteWrapperComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
