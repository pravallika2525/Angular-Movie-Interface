import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Movie2025Component } from './movie2025.component';

describe('Movie2025Component', () => {
  let component: Movie2025Component;
  let fixture: ComponentFixture<Movie2025Component>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [Movie2025Component]
    });
    fixture = TestBed.createComponent(Movie2025Component);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
