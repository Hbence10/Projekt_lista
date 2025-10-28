import { Component } from '@angular/core';
import { animate, query, stagger, state, style, transition, trigger } from '@angular/animations';
import { MainService } from '../main.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-city',
  standalone: false,
  templateUrl: './city.component.html',
  styleUrl: './city.component.css',
  animations : [
    // ------------------------------------------------------------------
    trigger("loadingAnimation", [ //betolteskor ez az animacio folyik le
      transition(":enter", [
        query(".cityColumn", [ //query = amelyik elemre hivatkozunk. FONTOS: az adott elemnek azon tagen belul kell lennie amelyiken van maga az animacio
          style({opacity : 0, transform: 'translateY(-150px)'}), //Az "alap" helyzet beallitasa
          stagger(220, [ //stagger = ez rakja ra a delayt a queryk koze, a szam a delay --> millisecben ertendo a szam
            animate("0.4s", style(
              {opacity : 1, transform: "none"} //A "veg" helyzet beallitasa
            ))
          ])
        ])
      ])
    ]),

    // ------------------------------------------------------------------
    trigger("imgAnimation", [ //amikor az adatokat szeretnenk latni --> akkor ez fogja eltuntetni szepen a kepeket
      state("false", style({
        opacity: 0,
      })),

      state("true", style({
        opacity: 1
      })),

      transition("true <=> false", animate("0.5s"))
    ]),

    // ------------------------------------------------------------------
    trigger("showDetails", [ //adott varosrol mutatja az adott adatokat
      state("true", style({
        transform : 'translateY(-480px)',
        opacity : 1,
      })),

      state("false", style({
        display: "none",
        opacity : 0,
      })),

      transition("true <=> false", animate("0.8s"))
    ]),

    // ------------------------------------------------------------------
    trigger("titleAnimation", [ //Adott varos nevenek az animacioja
      state("true", style({
        transform : 'translateY(0px)',
        opacity : 1,
      })),

      state("false", style({
        transform : 'translateY(-485px)',
        opacity : 1,
      })),

      transition("false <=> true", animate("0.8s")),
    ])
  ]
})
export class CityComponent {
  selectedCityId : number;
  showList : boolean[] = [true, true, true, true, true, true]
  constructor(public main : MainService, public router : Router){}

  checkForeCast(name : string){
    this.main.getGeoDetails(name, true, false)
    this.router.navigate(["/searchedWeather"])
  }
}
