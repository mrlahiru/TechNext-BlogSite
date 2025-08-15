import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DashboardwriterComponent } from './dashboardwriter.component';

describe('DashboardwriterComponent', () => {
  let component: DashboardwriterComponent;
  let fixture: ComponentFixture<DashboardwriterComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [DashboardwriterComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DashboardwriterComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
