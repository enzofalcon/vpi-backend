import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { PedidoDetalle } from 'src/app/models/Pedido/PedidoDetalle';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class RestauranteService {
  

Base = environment.base;
   
constructor( private httpClient:HttpClient) { }

public getPedidos(email: string): Observable<PedidoDetalle[]> {
  return this.httpClient.get<PedidoDetalle[]>( `${this.Base+'restaurante/getPedidos?idRestaurante='}${email}`);
}

public getPedidosPendientes(email: string): Observable<PedidoDetalle[]> {
  return this.httpClient.get<PedidoDetalle[]>( `${this.Base+'restaurante/getPedidosPendientes?idRestaurante='}${email}`);
}

}
//getPedidosPendientes