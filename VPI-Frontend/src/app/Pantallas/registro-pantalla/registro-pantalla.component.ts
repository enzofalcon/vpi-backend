import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-registro-pantalla',
  templateUrl: './registro-pantalla.component.html',
  styleUrls: ['./registro-pantalla.component.css']
})
export class RegistroPantallaComponent implements OnInit {
 
  lista: string[]=[];
  seleccionado: string = "Cliente";
  capturado: string;
  cliente: boolean = true;
  

  constructor() { }
  ngOnInit() {
    this.lista.push("Cliente")
    this.lista.push("Restaurante")
    
  }


  capturar() {
    this.capturado = this.seleccionado;
    if (this.capturado === "Restaurante")
      this.cliente = false;
      else
      this.cliente = true;
  }

 


}
