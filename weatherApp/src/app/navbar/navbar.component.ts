import { Component } from '@angular/core';
import { MainService } from '../main.service';
import { Router } from '@angular/router';
import { animate, state, style, transition, trigger } from '@angular/animations';

@Component({
  selector: 'app-navbar',
  standalone: false,

  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css',
  animations: [
    trigger("inputAnimation", [ //Az inputnak az animacioja:
      state("show", style({
        width: "200px",
        display : "block"
      })),

      state("hide", style({
        width: "0px",
        display : "none"
      })),

      transition("*<=>*", animate("1s"))
    ])
  ]
})
export class NavbarComponent {
  showInput : boolean = false
  searchedTown : string = ""

  constructor(public main : MainService, public route : Router){
  }

  ngOnInit(): void {
  }

  checkLocalWeather(destination : string){
    this.route.navigate(["/homePage"], {fragment: destination})
  }

  search(){
    if (this.searchedTown != ""){
      this.main.cityName = this.searchedTown
      this.main.getGeoDetails(this.searchedTown, true, false)
      this.route.navigate(["/searchedWeather"])
      this.showInput = false;
      // this.searchedTown = ""
    }
  }
}
