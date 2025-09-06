import { Component } from '@angular/core';
import { Moviemodel } from '../models/moviemodel';
import { MovieservService } from '../services/movieserv.service';

@Component({
  selector: 'app-drama',
  templateUrl: './drama.component.html',
  styleUrls: ['./drama.component.css']
})
export class DramaComponent {
  drama:Moviemodel[]=[];
constructor(private service:MovieservService){}
ngOnInit():void{
  this.service.alldramamovies().subscribe(data =>this.drama=data);
}
}
