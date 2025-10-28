export class foreCastDetails{
    constructor(
        public largestTemperature : number,
        public smallestTemperature : number,
        public windSpeed : number,
        public humidity : number, //paratartalom
        public cloud : number, //felhozet    
        public description : string,
        public avgDailyWeather: number,
        public avgNightWeather : number
    )
    {}
}