import { TestBed } from '@angular/core/testing';

import { PlagiarismBridgeService } from './plagiarism-bridge.service';

describe('PlagiarismBridgeService', () => {
  let service: PlagiarismBridgeService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(PlagiarismBridgeService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
