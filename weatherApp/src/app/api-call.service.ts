import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ApiCallService {
  apiKey : string = "c8edeb5996fc885b25329a34657abead"

  constructor(public http : HttpClient) { }

    // Megszerzi a latitude-ot es a longitude-ot:
    getGeoInfo(cityName : string) : Observable<any>{
      return this.http.get<any>(`http://api.openweathermap.org/geo/1.0/direct?q=${cityName}&appid=${this.apiKey}`)
    }

    // Megszerzi a jelenlegi idot:
    getDailyWeather(latitude: number, longitude : number, unit: string) : Observable<any>{
      return this.http.get<any>(`https://api.openweathermap.org/data/2.5/weather?lat=${latitude}&lon=${longitude}&appid=${this.apiKey}&units=${unit}`)
    }

    // Megszerzi az 5 napos elorejelzest:
    getForeCast(latitude: number, longitude : number, unit : string){
      return this.http.get<any>(`https://api.openweathermap.org/data/2.5/forecast?lat=${latitude}&lon=${longitude}&appid=${this.apiKey}&units=${unit}`)
    }
}
