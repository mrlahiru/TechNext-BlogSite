import { TestBed } from '@angular/core/testing';

import { ReaderRegisterService } from './reader-register.service';

describe('ReaderRegisterService', () => {
  let service: ReaderRegisterService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ReaderRegisterService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
