import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ReaderprofilenewComponent } from './readerprofilenew.component';

describe('ReaderprofilenewComponent', () => {
  let component: ReaderprofilenewComponent;
  let fixture: ComponentFixture<ReaderprofilenewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ReaderprofilenewComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ReaderprofilenewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
