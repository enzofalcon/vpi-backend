import { Component, OnInit } from '@angular/core';
import { PedidoDetalle } from 'src/app/models/Pedido/PedidoDetalle';
import { RestauranteService } from 'src/app/service/Restaurante/restaurante.service';
import { TokenService } from 'src/app/service/token.service';
import { ToastrService } from 'ngx-toastr';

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
    private toastr: ToastrService,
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
    this.restauranteService.getPedidosSinPendientes(this.email).subscribe(
      data => {
        this.pedidos = data;
        
      },
      err => {
        console.log(err);
      }
    );
  }

  ingresarPagoEnEfectivo(pedidoID: number){
    this.restauranteService.registrarPago(pedidoID).subscribe(
      data=> {
        this.toastr.success('Pago ingresado con exito', '',{
          timeOut: 3000, positionClass: 'toast-top-center'
        });
        console.log(data);
        this.cargarPedidos();
        },
        err=>{
         this.toastr.error( 'error', '',{
            timeOut: 3000, positionClass: 'toast-top-center',
          });
         console.log(err);
        }
      );
    }

}
