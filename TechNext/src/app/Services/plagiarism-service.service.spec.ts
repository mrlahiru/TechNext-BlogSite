import { TestBed } from '@angular/core/testing';

import { PlagiarismServiceService } from './plagiarism-service.service';

describe('PlagiarismServiceService', () => {
  let service: PlagiarismServiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(PlagiarismServiceService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
