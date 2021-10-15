import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Menu } from '../../../models/Restaurante/Menu';
import { ClienteService } from '../../../service/Cliente/cliente.service';
import { Agregado } from '../../../models/Restaurante/Agregado';
import { FormBuilder, FormGroup, FormArray, FormControl, Validators } from '@angular/forms';
import { Item } from 'src/app/models/Cliente/Item';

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
  indexAgregado: number;
  isAgregado: boolean;
  form: FormGroup;
  checkArray: FormArray = new FormArray([]);
  item: Item ;
  nombreItem: string = '';
  nombre1: string = '';
  
  
  
  constructor(
    private router: Router,
    private activatedRoute : ActivatedRoute,
    private clienteService: ClienteService,
    private fb: FormBuilder
  ) { 
    
}
  ngOnInit(){
    this.cargarMenus();
    this.costoAgregdo=0;
    this.cantModal=1;
    this.isAgregado=false;
    this.form = this.fb.group({
    checkArray: this.fb.array([])
    })
    

    
    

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

OnSumAgregado(costoAgregadoModal: number, index: number ){
  this.costoAgregdo += costoAgregadoModal;
  this.indexAgregado = index;

 
}
OnRestgregado(costoAgregadoModal: number, index: number ){
  if(this.costoAgregdo>0){
  this.costoAgregdo -= costoAgregadoModal;
  this.indexAgregado = index;
  
  }
  

}
OnClose(){
  this.costoAgregdo=0;
  this.cantModal=1;
  
 this.limpiarForm();
  
  
}



onCheckboxChange(e) {
    this.checkArray = this.form.get('checkArray') as FormArray;

  if (e.target.checked) {
    this.checkArray.push(new FormControl(e.target.value));
  } else {
    let i: number = 0;
    this.checkArray.controls.forEach((item: FormControl) => {
      if (item.value == e.target.value) {
        this.checkArray.removeAt(i);
        return;
      }
      i++;
    });
  }
  
}


submitForm() {
  console.log(this.form.value)
  
  this.checkArray.controls.forEach((item: FormControl) => { 
   
    this.nombreItem = this.nombreItem.concat(' ',String(item.value));
 
    });
    console.log("nombreItem: "+this.nombreItem);

  this.limpiarForm();
  
}


limpiarForm(){
  let i: number = 0;
  this.checkArray.controls.forEach((item: FormControl) => {
   
     this.checkArray.removeAt(i);
  
    });
    this.nombreItem = '';
  }

  getStringValue(value: any): string {
    return String(value);
}

}




