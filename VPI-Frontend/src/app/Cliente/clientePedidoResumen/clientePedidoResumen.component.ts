import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ClienteService } from 'src/app/service/Cliente/cliente.service';
import { Restaurante } from '../../models/Restaurante/Restaurante';
import { Item } from '../../models/Cliente/Item';

@Component({
  selector: 'app-clientePedidoResumen',
  templateUrl: './clientePedidoResumen.component.html',
  styleUrls: ['./clientePedidoResumen.component.css']
})
export class ClientePedidoResumenComponent implements OnInit {

  constructor(
    private router: Router,
    private activatedRoute : ActivatedRoute,
    private clienteService: ClienteService,
  ) { }
  nombreRestaurante: string;
  restaurante : Restaurante;
  precioEnvio : number = 0;
  itemArray : Item[]= [];
  costoMenus : number = 0;
  costoTotal : number = 0;

  ngOnInit() {

    this.cargarDatosRest();
    
  }
  
  cargarDatosRest() {
    this.cargarItem();
    this.nombreRestaurante = this.activatedRoute.snapshot.params.nombreRestaurante;
    this.clienteService.getDatosRestaurante(this.nombreRestaurante).subscribe(
      data => {
        this.restaurante = data;
        this.precioEnvio = this.restaurante.precioEnvio;
        var cm = 0;
    for(let i in this.itemArray){
      cm = this.itemArray[i].precio;
      this.costoMenus += cm;
    }
   // var pe = this.restaurante.precioEnvio;
    this.costoTotal = this.costoMenus+this.precioEnvio;
       console.log(data)
      },
      err => {
        console.log(err);
      }
    );
   
  //  this.calcularCosto();
  }

  cargarItem(){
   var array = localStorage.getItem('Items');
   this.itemArray = JSON.parse(array);
   console.log("Items: "+this.itemArray);
  }
  
  calcularCosto(){
    var cm = 0;
    for(let i in this.itemArray){
      cm = this.itemArray[i].precio;
      this.costoMenus += cm;
    }
   // var pe = this.restaurante.precioEnvio;
    this.costoTotal = this.costoMenus+this.precioEnvio;
    console.log("costoTotal" + this.costoTotal);

  }

}
