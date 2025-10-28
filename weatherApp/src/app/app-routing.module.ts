import { ForecastContainerComponent } from './forecast-container/forecast-container.component';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { HomePageComponent } from './home-page/home-page.component';

const routes: Routes = [
  {path: "", component: HomePageComponent, data:{local: "true"}},
  {path: "homePage", component: HomePageComponent, data: {local: "true"}},
  {path: "searchedWeather", component: ForecastContainerComponent, data: {local: "false"}}
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
