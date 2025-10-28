import { NgModule } from '@angular/core';
import { BrowserModule, provideClientHydration, withEventReplay } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HomePageComponent } from './home-page/home-page.component';
import { NavbarComponent } from './navbar/navbar.component';
import { FooterComponent } from './footer/footer.component';
// import { ForecastColumnComponent } from './forecast-column/forecast-column.component';
import { FormsModule } from '@angular/forms';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { HttpClientModule, provideHttpClient, withFetch, withJsonpSupport } from '@angular/common/http';
import { CityComponent } from './city/city.component';
import { ColumnTemplateComponent } from './column-template/column-template.component';
import { ForecastContainerComponent } from './forecast-container/forecast-container.component';
import { CitySmallComponent } from './city-small/city-small.component';

@NgModule({
  declarations: [
    AppComponent,
    HomePageComponent,
    NavbarComponent,
    FooterComponent,
    CityComponent,
    ColumnTemplateComponent,
    ForecastContainerComponent,
    CitySmallComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule,
    BrowserAnimationsModule
  ],
  providers: [
    provideClientHydration(),
    provideHttpClient(
     withFetch(),
     withJsonpSupport()
    ),
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }
