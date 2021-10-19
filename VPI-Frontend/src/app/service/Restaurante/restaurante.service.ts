import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { PedidoConfirmar } from 'src/app/models/Pedido/PedidoConfirmar';
import { PedidoDetalle } from 'src/app/models/Pedido/PedidoDetalle';
import { environment } from 'src/environments/environment';
import { Agregado } from '../../models/Restaurante/Agregado';
import { AbrirCerrar } from '../../models/Restaurante/AbrirCerrar';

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
public confirmPedido(pedidoConfirm: PedidoConfirmar): Observable<PedidoConfirmar> {
  return this.httpClient.post<PedidoConfirmar>(this.Base + 'restaurante/confirmarPedido/', pedidoConfirm);
}

public crearAgregado(agregado: Agregado): Observable<Agregado> {
  return this.httpClient.post<Agregado>(this.Base + 'restaurante/altaAgregado/', agregado);
}

public idAbierto(email: string): Observable<boolean> {
  return this.httpClient.get<boolean>( `${this.Base+'restaurante/isAbierto?idRestaurante='}${email}`);
}

public abrirCerrarRest(abierto: AbrirCerrar): Observable<AbrirCerrar> {
  return this.httpClient.post<AbrirCerrar>(this.Base + 'restaurante/abrirCerrar/', abierto);
}

}
