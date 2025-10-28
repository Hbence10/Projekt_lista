import { CurentWeather } from "./currentWeather.model";

export class City{
    constructor(
        public name : string,
        public country : string,
        public img : string,
        public currentWeather : CurentWeather = new CurentWeather(0, "", 0, 0, 0, 0, 0,0, 0)
    ){}
}
