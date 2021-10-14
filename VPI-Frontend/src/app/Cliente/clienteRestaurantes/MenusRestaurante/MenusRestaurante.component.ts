import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Menu } from '../../../models/Restaurante/Menu';
import { ClienteService } from '../../../service/Cliente/cliente.service';
import { Agregado } from '../../../models/Restaurante/Agregado';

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
  agregados: Agregado[];
  agregadoSeleccinado: number;
  costoAgregdo: number;
  totalAgregdo: number = 0;

  
  constructor(
    private router: Router,
    private activatedRoute : ActivatedRoute,
    private clienteService: ClienteService
  ) { }

  ngOnInit(){
    this.cargarMenus();
    this.costoAgregdo=0;
    this.cantModal=1;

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
  this.cargarAgregados();
}

Oncantidad(){
  this.cantidad = this.cantModal;
  this.costo = this.costoSinCantidad*this.cantidad;
}

cargarAgregados(): void {
  this.clienteService.getAgrados(this.idMenu).subscribe(
    data => {
      this.agregados = data;
      console.log(data)
    },
    err => {
      console.log(err);
    }
  );
}

OnSumAgregado(costoAgregadoModal: number ){
  this.costoAgregdo += costoAgregadoModal;
 // this.totalAgregdo = 

}
OnRestgregado(costoAgregadoModal: number ){
  if(this.costoAgregdo>0){
  this.costoAgregdo -= costoAgregadoModal;
  }

}
OnClose(){
  this.costoAgregdo=0;
  this.cantModal=1;
}

}