import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CourseForms } from './course-forms';

describe('CourseForms', () => {
  let component: CourseForms;
  let fixture: ComponentFixture<CourseForms>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CourseForms],
    }).compileComponents();

    fixture = TestBed.createComponent(CourseForms);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
