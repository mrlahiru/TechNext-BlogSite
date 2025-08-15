import { TestBed } from '@angular/core/testing';

import { WriterProfileService } from './writer-profile.service';

describe('WriterProfileService', () => {
  let service: WriterProfileService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(WriterProfileService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
