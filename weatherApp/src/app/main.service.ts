import { foreCastDetails } from './.models/foreCast.model';
import { City } from './.models/city.model';
import { Injectable } from '@angular/core';
import { ApiCallService } from './api-call.service';
import { CookieService } from 'ngx-cookie-service';
import { CurentWeather } from './.models/currentWeather.model';

@Injectable({
  providedIn: 'root'
})
export class MainService {
  unitSigns : string[] = ["°C", "°K", "°F"] //Az osszes unitnak a jele
  units : string[] = ["metric", "standard", "imperial"] //Az osszes unitnak a neve az api-hoz
  selectedUnit : string; //A user altal kivalasztott unit
  selectedUnitSign : string; //A user altal kivalasztott unitnak a jele
  foreCast : foreCastDetails[] = [] //az adott varosnak az elorejelzese
  selectedDaysNames : string[] = [] //a mosthoz viszonyitott kovetkezo 4 napnak a neve
  selectedDates : number[][] = [] //a mosthoz viszonyitott kovetkezo 4 napnak a datuma
  dayNames : string[] = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"] //a napoknak a nevei
  nowDate : Date = new Date() //jelenlegi datum
  cityName : string = "" //az adott varosnak a neve a foreCasthez
  local : string = "true" //Hogy az adott elorejelzes helyi-e
  cities : City[] = [ // Az 5 alap város
    new City("Paris", "France", "Paris.jpg"),
    new City("New York", "USA", "NewYork.jpg"),
    new City("Tokyo", "Japan", "Tokyo.jpg"),
    new City("London", "UK", "London.jpg"),
    new City("Kyoto", "Japan", "Kyoto.jpg"),
  ]

  constructor(public apiCall : ApiCallService, public cookie : CookieService) {
    this.selectedUnit  = cookie.get("selectedUnit") == "" ? "metric" : cookie.get("selectedUnit") //lenyegeben cookival kell megoldani azt amit localStorageal nem lehet
    this.selectedUnitSign = this.unitSigns[this.units.indexOf(this.selectedUnit)] //A mar kivalasztott unitnak a jele
    this.getCitiesWeathers() //Lekeri kezdeskor a 6 varosnak a jelenlegi idejet
    this.setDates() //Beallitja a foreCasthoz a datumokat
  }

  getCitiesWeathers(){
    for(let i : number = 0; i< 5; i++){
      this.getGeoDetails(this.cities[i].name, false, false, i)
    }
  }

  // Az adott telepulesrol szerzi meg a jelenlegi idot:
  getCurentWeather(details: number[], index : number){
    this.apiCall.getDailyWeather(details[0], details[1], this.selectedUnit).subscribe(res => this.cities[index].currentWeather = this.setCurrentWeather(res))
  }

  // Az adott telepulesrol szerzi meg az elore jelzest
  getForecast(details: number[], local:boolean){
    this.apiCall.getForeCast(details[0], details[1], this.selectedUnit).subscribe(res => this.setForeCast(res, local))
  }

  // Az adott telepulesnek szerzi meg a koordinatait
  getGeoDetails(name : string, foreCast : boolean, local:boolean, index : number = 0){
    if (foreCast){
      this.apiCall.getGeoInfo(name).subscribe(res => this.getForecast([res[0].lat, res[0].lon], local))
    } else {
      this.apiCall.getGeoInfo(name).subscribe(res => this.getCurentWeather([res[0].lat, res[0].lon], index))
    }
  }

    // Mertekegyseg valto:
    switchUnit(newUnit : string){
      this.selectedUnit = newUnit
      this.cookie.set("selectedUnit", this.selectedUnit)
      this.selectedUnitSign = this.unitSigns[this.units.indexOf(this.selectedUnit)]

      // OKA: Ha a mertekegyseg valtozik akkor ujra le kell hivni mert a mertekegyseg valtassal az adatok is megvaltozik
      // Azert kell megvizsgalni, hogy helyi adat, mert a keresett es helyi idot mas functionok hivjak le
      if(this.local === "true"){ // Ha helyi akkor ugye a GEO API functionet kell hasznalni
        console.log("helyi ido")
        this.getLocalPosition()
      } else if (this.local === "false"){ //Ha nem helyi akkor le kell hivni meg egy API-t a koordinatak miatt
        console.log("nem helyi ido")
        this.getGeoDetails(this.cityName, true, false)
      }

      this.getCitiesWeathers() //A varosok idojarasa mindenkepp megvaltozik
    }

  setForeCast(res : any, local : boolean){
    this.cityName = res.city.name
    this.foreCast = []
    let todayData : Date = new Date() //a mai datum
    const days : any[][] = [[],[],[],[]] //a 4 nap amelyeknek az elorejelzeset lehet majd megnezni
    let counter : number = 0 //szamlalo, igy egy fokkal egyszerubb a teljes napok szetvalasztasa

    for(let i : number = 0; i < res.list.length; i += 1){
      if(!(res.list[i].dt_txt as string).includes(`${todayData.getMonth() + 1}-${todayData.getDate()}`)){
        if(String(counter / 8)[0] == "4"){
          break
        }
        days[Number(String(counter / 8)[0])].push(res.list[i])
        counter+=1
      }
    }

    for(let i : number = 0; i<4; i++){
        this.foreCast.push(new foreCastDetails(days[i][4].main.temp_max, days[i][7].main.temp_min,days[i][4].wind.speed,days[i][4].main.humidity,days[i][4].clouds.all,days[i][4].weather[0].description,this.getAvarageTemp(days[i], [2, 3, 4, 5]),this.getAvarageTemp(days[i], [0, 1, 6, 7])))
    }
  }

  // Az elorejelzesnek a datumait/napjainak a nevet normalisan beallitja:
  setDates(){
    let dayCounter = this.nowDate.getDay(); //a napoknak a szamlaloja
    let dayDateCounter : number = this.nowDate.getDate() + 1 //a napok datumaihoz szamlalo

    for(let i : number = 0; i < 4; i++){
      this.selectedDates.push([this.nowDate.getMonth() + 1, dayDateCounter])
      if(dayCounter == 7){
        dayCounter = 0
      }
      this.selectedDaysNames.push(this.dayNames[dayCounter])
      dayCounter += 1
      dayDateCounter += 1
    }
  }

  // Lenyegeben egy atlag szamito fugveny:
  getAvarageTemp(day : any[], indexList: number[]) : number{
    let avg : number = 0
    for(let i : number = 0; i<4; i++){
      avg += day[indexList[i]].main.feels_like
    }
    avg /= 4
    return Math.round(avg)
  }

  // GEO API - lenyegeben visszaadja a user tartozkodasi helyet ha beleegyezik
  getLocalPosition(){
    if(navigator.geolocation){
      navigator.geolocation.getCurrentPosition((position) => this.getForecast([position.coords.latitude, position.coords.longitude], true))
    }
  }

  // Visszaadja a jelenlegi idot az adott varoshoz
  setCurrentWeather(res : any) : CurentWeather{
    return new CurentWeather(Math.round(res.main.feels_like), res.weather[0].description, Math.round(res.main.temp_max), Math.round(res.main.temp_min), res.main.humidity, res.clouds.all, res.wind.speed,res.wind.gust, 0)
  }
}
