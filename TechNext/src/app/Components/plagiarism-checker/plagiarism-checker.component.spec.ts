import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PlagiarismCheckerComponent } from './plagiarism-checker.component';

describe('PlagiarismCheckerComponent', () => {
  let component: PlagiarismCheckerComponent;
  let fixture: ComponentFixture<PlagiarismCheckerComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [PlagiarismCheckerComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PlagiarismCheckerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
