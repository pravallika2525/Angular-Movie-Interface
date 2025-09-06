import { Component, OnInit } from '@angular/core';
import { Moviemodel } from '../models/moviemodel';
import { MovieservService } from '../services/movieserv.service';

@Component({
  selector: 'app-action',
  templateUrl: './action.component.html',
  styleUrls: ['./action.component.css']
})
export class ActionComponent{

  action: Moviemodel[] = [];

  constructor(private services: MovieservService) {}

  ngOnInit(): void {
    this.services.allmovies().subscribe(data => this.action = data);
  }
}
