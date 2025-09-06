import { Component } from '@angular/core';
import { Moviemodel } from '../models/moviemodel';
import { MovieservService } from '../services/movieserv.service';

@Component({
  selector: 'app-horror',
  templateUrl: './horror.component.html',
  styleUrls: ['./horror.component.css']
})
export class HorrorComponent {
  horror:Moviemodel[]=[];
constructor(private service:MovieservService){}
ngOnInit():void{
  this.service.allhorrormovies().subscribe(data =>this.horror=data);
}
}
