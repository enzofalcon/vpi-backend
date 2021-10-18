import { Component, OnInit } from '@angular/core';
import { TokenService } from '../service/token.service';
import { FooterComponent } from '../footer/footer.component';
import { RestauranteService } from '../service/Restaurante/restaurante.service';
import { PedidoDetalle } from '../models/Pedido/PedidoDetalle';

@Component({
  selector: 'app-index',
  templateUrl: './index.component.html',
  styleUrls: ['./index.component.css']
})
export class IndexComponent implements OnInit {

  isCliente = false;
  isLogged = false;
  email = ''; 
  roles : string[];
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

    this.roles = this.tokenService.getAuthorities();
    this.roles.forEach( rol=>{
      if(rol === 'Cliente'){
        this.isCliente = true; 
      }
    })

    this.cargarPedidosPendientes();
  }

  /**Restaurante**/

  cargarPedidosPendientes() {
    this.email = this.tokenService.getUsername();
    this.restauranteService.getPedidosPendientes(this.email).subscribe(
      data => {
        this.pedidos = data;
        
      },
      err => {
        console.log(err);
      }
    );
  }

}