import { TestBed } from '@angular/core/testing';

import { MovieservService } from './movieserv.service';

describe('MovieservService', () => {
  let service: MovieservService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(MovieservService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
