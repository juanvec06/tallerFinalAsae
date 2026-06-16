import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EstadisticasWrapperComponent } from './estadisticas-wrapper.component';

describe('EstadisticasWrapperComponent', () => {
  let component: EstadisticasWrapperComponent;
  let fixture: ComponentFixture<EstadisticasWrapperComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EstadisticasWrapperComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(EstadisticasWrapperComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
