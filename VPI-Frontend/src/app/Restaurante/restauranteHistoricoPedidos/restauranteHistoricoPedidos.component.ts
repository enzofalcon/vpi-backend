import { Component, OnInit } from '@angular/core';
import { PedidoDetalle } from 'src/app/models/Pedido/PedidoDetalle';
import { RestauranteService } from 'src/app/service/Restaurante/restaurante.service';
import { TokenService } from 'src/app/service/token.service';

@Component({
  selector: 'app-restauranteHistoricoPedidos',
  templateUrl: './restauranteHistoricoPedidos.component.html',
  styleUrls: ['./restauranteHistoricoPedidos.component.css']
})
export class RestauranteHistoricoPedidosComponent implements OnInit {

  isCliente = false;
  isLogged = false;
  email = ''; 
  pedidos: PedidoDetalle[] = [];



  constructor(
    private tokenService: TokenService,
    private restauranteService: RestauranteService,
  ) { }

  ngOnInit() {
    if(this.tokenService.getToken()){
      this.isLogged = true;
      this.email = this.tokenService.getUsername();
    }else{
      this.isLogged = false;
      this.email = '';
    }

    this.cargarPedidos();
  }

  cargarPedidos() {
    this.email = this.tokenService.getUsername();
    this.restauranteService.getPedidos(this.email).subscribe(
      data => {
        this.pedidos = data;
        
      },
      err => {
        console.log(err);
      }
    );
  }

}
