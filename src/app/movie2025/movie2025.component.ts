import { Component } from '@angular/core';
import { Moviemodel } from '../models/moviemodel';
import { MovieservService } from '../services/movieserv.service';

@Component({
  selector: 'app-movie2025',
  templateUrl: './movie2025.component.html',
  styleUrls: ['./movie2025.component.css']
})
export class Movie2025Component {
 movie2025:Moviemodel[]=[];
constructor(private service:MovieservService){}
ngOnInit():void{
  this.service.all2025movies().subscribe(data =>this.movie2025=data);
}
}