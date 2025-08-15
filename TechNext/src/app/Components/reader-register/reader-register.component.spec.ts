import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ReaderRegisterComponent } from './reader-register.component';

describe('ReaderRegisterComponent', () => {
  let component: ReaderRegisterComponent;
  let fixture: ComponentFixture<ReaderRegisterComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ReaderRegisterComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ReaderRegisterComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
