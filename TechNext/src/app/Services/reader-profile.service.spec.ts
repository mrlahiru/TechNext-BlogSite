import { TestBed } from '@angular/core/testing';

import { ReaderProfileService } from './reader-profile.service';

describe('ReaderProfileService', () => {
  let service: ReaderProfileService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ReaderProfileService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
