import { Component, OnInit } from '@angular/core';
import { ClienteService } from 'src/app/service/Cliente/cliente.service';
import { TokenService } from 'src/app/service/token.service';

@Component({
  selector: 'app-cliente-mi-perfil',
  templateUrl: './cliente-mi-perfil.component.html',
  styleUrls: ['./cliente-mi-perfil.component.css']
})
export class ClienteMiPerfilComponent implements OnInit {

  miCalificacion: number = 0.0;
  constructor(
    private clienteService: ClienteService,
    private tokenService: TokenService,
  ) { }

  ngOnInit() {
    this.obtenerMiCalificacion();
  }

  obtenerMiCalificacion(){
    this.clienteService.obtenerMiCalificacion(this.tokenService.getUsername()).subscribe(
      data=>{
        this.miCalificacion = data;
      }
    )
  }

  eliminarMiCuenta(){

  }

}
