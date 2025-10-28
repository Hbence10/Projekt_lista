import { Component, Input } from '@angular/core';
import { MainService } from '../main.service';
import { City } from '../.models/city.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-city-small',
  standalone: false,

  templateUrl: './city-small.component.html',
  styleUrl: './city-small.component.css'
})
export class CitySmallComponent {
  @Input() city : City;

  constructor(public main : MainService,public router : Router){}

  ngOnInit(): void {
  }

  checkForeCast(name : string){
    this.main.getGeoDetails(name, true, false)
    this.router.navigate(["/searchedWeather"])
  }
}
