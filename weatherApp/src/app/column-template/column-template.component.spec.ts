import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ColumnTemplateComponent } from './column-template.component';

describe('ColumnTemplateComponent', () => {
  let component: ColumnTemplateComponent;
  let fixture: ComponentFixture<ColumnTemplateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ColumnTemplateComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ColumnTemplateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
