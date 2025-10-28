export class CurentWeather{
    constructor(
        public normalTemperature : number,
        public mainTitle : string,
        public maxTemperature : number,
        public minTemperature : number,
        public humidity : number,
        public cloud : number,
        public windSpeed : number,
        public windGust : number,
        public rain : number
    ){}
}