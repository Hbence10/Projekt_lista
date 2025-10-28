import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CitySmallComponent } from './city-small.component';

describe('CitySmallComponent', () => {
  let component: CitySmallComponent;
  let fixture: ComponentFixture<CitySmallComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [CitySmallComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CitySmallComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
