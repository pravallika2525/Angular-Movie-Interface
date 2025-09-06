import { Component } from '@angular/core';
import { Moviemodel } from '../models/moviemodel';
import { MovieservService } from '../services/movieserv.service';

@Component({
  selector: 'app-trending',
  templateUrl: './trending.component.html',
  styleUrls: ['./trending.component.css']
})
export class TrendingComponent {
 trending:Moviemodel[]=[];
constructor(private service:MovieservService){}
ngOnInit():void{
  this.service.alltrendingmovies().subscribe(data =>this.trending=data);
}
}