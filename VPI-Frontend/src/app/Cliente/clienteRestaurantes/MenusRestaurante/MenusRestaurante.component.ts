import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Menu } from '../../../models/Restaurante/Menu';
import { ClienteService } from '../../../service/Cliente/cliente.service';

@Component({
  selector: 'app-MenusRestaurante',
  templateUrl: './MenusRestaurante.component.html',
  styleUrls: ['./MenusRestaurante.component.scss']
})
export class MenusRestauranteComponent implements OnInit {

  nombreRestaurante: string;
  menus: Menu[];
  idMenu: number;
  nombre: string;
  costo: number;
  cantidad: number;
  cantModal: number;
  costoSinCantidad: number;

  
  constructor(
    private router: Router,
    private activatedRoute : ActivatedRoute,
    private clienteService: ClienteService
  ) { }

  ngOnInit(){
    this.cargarMenus();

}


cargarMenus(): void {
  this.nombreRestaurante = this.activatedRoute.snapshot.params.idRestaurante;
  this.clienteService.getMenusRestaurante(this.nombreRestaurante).subscribe(
    data => {
      this.menus = data;
      console.log(data)
    },
    err => {
      console.log(err);
    }
  );
}

seleccionado(idMenu: number,nombre: string, costo:number, descuento:number):void{
  this.idMenu = idMenu;
  this.nombre = nombre;
  this.costoSinCantidad = costo-(costo*descuento)/100;
  this.costo = this.costoSinCantidad;
}

Oncantidad(){
  this.cantidad = this.cantModal;
  this.costo = this.costoSinCantidad*this.cantidad;
}


}