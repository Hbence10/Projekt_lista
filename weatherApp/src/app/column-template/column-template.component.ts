import { Component, Input } from '@angular/core';
import { foreCastDetails } from '../.models/foreCast.model';
import { MainService } from '../main.service';

@Component({
  selector: 'app-column-template',
  standalone: false,

  templateUrl: './column-template.component.html',
  styleUrl: './column-template.component.css'
})
export class ColumnTemplateComponent {
  @Input() local : boolean; //ha soblonkent hasznalom, akkor igy a local kerdese is egyszeru lehetD
  @Input() detailList : any[]; //lenyegeben ezt a componentet igy egy sablonkent lehetne hasznalni
  animationState : string = "hideDetails"
  showColumns : boolean[] = [false, false, false, false]
  foreCast : foreCastDetails[] = [];

  constructor(public main : MainService){
  }

  ngOnInit(): void {
    this.main.getLocalPosition()
  }
}
