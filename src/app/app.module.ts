import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import{HttpClientModule} from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { ActionComponent } from './action/action.component';
import { DramaComponent } from './drama/drama.component';
import { HorrorComponent } from './horror/horror.component';
import { RecentComponent } from './recent/recent.component';
import { TrendingComponent } from './trending/trending.component';
import { Movie2025Component } from './movie2025/movie2025.component';

@NgModule({
  declarations: [
    AppComponent,
    ActionComponent,
    DramaComponent,
    HorrorComponent,
    RecentComponent,
    TrendingComponent,
    Movie2025Component
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
HttpClientModule
  
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
