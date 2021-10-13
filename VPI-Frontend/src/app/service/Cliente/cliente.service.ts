import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Restaurante } from 'src/app/models/Restaurante/Restaurante';

@Injectable({
  providedIn: 'root'
})
export class ClienteService {

 

authURL = 'http://localhost:8282/cliente/'

constructor( private httpClient:HttpClient) { }



public getAllRestaurantes(): Observable<Restaurante[]> {
  return this.httpClient.get<Restaurante[]>('http://localhost:8282/cliente/getAllRestaurantes');
}


}