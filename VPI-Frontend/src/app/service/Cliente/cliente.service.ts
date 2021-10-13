import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Restaurante } from 'src/app/models/Restaurante/Restaurante';
import { Menu } from '../../models/Restaurante/Menu';

@Injectable({
  providedIn: 'root'
})
export class ClienteService {

 

URL = 'http://localhost:8282/cliente/'

constructor( private httpClient:HttpClient) { }



public getAllRestaurantes(): Observable<Restaurante[]> {
  return this.httpClient.get<Restaurante[]>( this.URL+'getAllRestaurantes');
}

public getMenusRestaurante(idRestaurante: string): Observable<Menu[]> {
  return this.httpClient.get<Menu[]>( `${this.URL+'getMenusRestaurante?nombreRestaurante='}${idRestaurante}`);
}




}