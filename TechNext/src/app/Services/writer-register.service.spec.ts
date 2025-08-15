import { TestBed } from '@angular/core/testing';

import { WriterRegisterService } from './writer-register.service';

describe('WriterRegisterService', () => {
  let service: WriterRegisterService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(WriterRegisterService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
