import { Component } from '@angular/core';
import { Moviemodel } from '../models/moviemodel';
import { MovieservService } from '../services/movieserv.service';

@Component({
  selector: 'app-recent',
  templateUrl: './recent.component.html',
  styleUrls: ['./recent.component.css']
})
export class RecentComponent {
 recent:Moviemodel[]=[];
constructor(private service:MovieservService){}
ngOnInit():void{
  this.service.allrecentmovies().subscribe(data =>this.recent=data);
}
}