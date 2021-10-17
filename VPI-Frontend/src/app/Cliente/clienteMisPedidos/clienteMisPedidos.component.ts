import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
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
    private tokenService: TokenService
  ) { }

  email: string;
  pedidos: PedidoDetalle[] = [];

  ngOnInit() {
    this.cargarPedidos();
  }

  cargarPedidos() {
    this.email = this.tokenService.getUsername();
    this.clienteService.getPedidos(this.email).subscribe(
      data => {
        this.pedidos = data;
          console.log(data)
      },
      err => {
        console.log(err);
      }
    );
  }

}
