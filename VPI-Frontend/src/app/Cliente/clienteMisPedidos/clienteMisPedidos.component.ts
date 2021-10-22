import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { Reclamo } from 'src/app/models/Reclamo/Reclamo';
import { ClienteService } from 'src/app/service/Cliente/cliente.service';
import { TokenService } from 'src/app/service/token.service';
import { Pedido } from '../../models/Pedido/Pedido';
import { PedidoDetalle } from '../../models/Pedido/PedidoDetalle';

@Component({
  selector: 'app-clienteMisPedidos',
  templateUrl: './clienteMisPedidos.component.html',
  styleUrls: ['./clienteMisPedidos.component.css']
})
export class ClienteMisPedidosComponent implements OnInit {

  constructor(
    private router: Router,
    private activatedRoute : ActivatedRoute,
    private clienteService: ClienteService,
    private tokenService: TokenService,
    private toastr : ToastrService
  ) { }

  email: string;
  pedidos: PedidoDetalle[] = [];
  pago: string;
  filtro: string;
  seleccionado: string = "";
  capturado: string;
  comentario: string = "";
  reclamo: Reclamo;
  idPedidoSeleccionado: number;


  ngOnInit() {
    this.cargarPedidos();
    this.filtro = 'none'
    console.log(this.filtro)
  }

  cargarPedidos() {
    this.email = this.tokenService.getUsername();
    this.clienteService.getPedidos(this.email).subscribe(
      data => {
        this.pedidos = data;
        
      },
      err => {
        console.log(err);
      }
    );
  }

  setFiltro(filtro: string){
    this.filtro = filtro;
    console.log('set' + this.filtro)
  }

  getFiltro(){
    console.log('get' + this.filtro)
    return this.filtro;
  }

  realizarReclamo(){
    console.log(this.seleccionado);
    this.reclamo = new Reclamo(0,this.idPedidoSeleccionado,"",this.seleccionado,this.comentario,new Date());  
    this.clienteService.realizarReclamo(this.reclamo).subscribe(
      data=> {
        this.toastr.success('Reclamo enviado con exito', '',{
          timeOut: 3000, positionClass: 'toast-top-center'
        });
        },
        err=>{
          //this.errMsj = err.error;
         this.toastr.error( 'error', '',{
            timeOut: 3000, positionClass: 'toast-top-center',
          });
         console.log(err);
        }
      );
    }

    seleccionPedido(pedido: Pedido){
      this.idPedidoSeleccionado = pedido.idPedido;
    }



}
