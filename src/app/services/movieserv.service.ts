import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Moviemodel } from '../models/moviemodel';

@Injectable({
  providedIn: 'root'
})
export class MovieservService {

  private baseurl = "http://localhost:8081/api/v1"
  constructor(private http: HttpClient) { }

  allmovies(): Observable<Moviemodel[]> {
    return this.http.get<Moviemodel[]>(`${this.baseurl}/get`);
  }

 alldramamovies(): Observable<Moviemodel[]> {
    return this.http.get<Moviemodel[]>(`${this.baseurl}/getdrama`);
  }
  
 allhorrormovies(): Observable<Moviemodel[]> {
    return this.http.get<Moviemodel[]>(`${this.baseurl}/gethorror`);
  }

   allrecentmovies(): Observable<Moviemodel[]> {
    return this.http.get<Moviemodel[]>(`${this.baseurl}/getrecent`);
  }

   alltrendingmovies(): Observable<Moviemodel[]> {
    return this.http.get<Moviemodel[]>(`${this.baseurl}/gettrend`);
  }

   all2025movies(): Observable<Moviemodel[]> {
    return this.http.get<Moviemodel[]>(`${this.baseurl}/get2025`);
  }



}

