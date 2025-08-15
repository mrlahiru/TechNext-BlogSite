import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManageArticalsComponent } from './manage-articals.component';

describe('ManageArticalsComponent', () => {
  let component: ManageArticalsComponent;
  let fixture: ComponentFixture<ManageArticalsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ManageArticalsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ManageArticalsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
