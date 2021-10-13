import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRouteSnapshot } from '@angular/router';
import { Restaurante } from 'src/app/models/Restaurante/Restaurante';
import { AuthService } from 'src/app/service/auth.service';
import { ClienteService } from '../../service/Cliente/cliente.service';

@Component({
  selector: 'app-clienteRestaurantes',
  templateUrl: './clienteRestaurantes.component.html',
  styleUrls: ['./clienteRestaurantes.component.scss']
})
export class ClienteRestaurantesComponent implements OnInit {

  restaurantes: Restaurante[] = [];

  constructor(private clienteService: ClienteService, private router : Router) { }

  ngOnInit() {
    this.cargarRestaurantes();

  }


  cargarRestaurantes(): void {
    this.clienteService.getAllRestaurantes().subscribe(
      data => {
        this.restaurantes = data;
        console.log(data)
      },
      err => {
        console.log(err);
      }
    );
  }

}