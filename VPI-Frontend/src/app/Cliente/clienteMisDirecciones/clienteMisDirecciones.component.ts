import { Component, OnInit } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { ClienteService } from 'src/app/service/Cliente/cliente.service';
import { TokenService } from 'src/app/service/token.service';
import { Direccion } from '../../models/Cliente/Direccion';
import { Email } from '../../models/usuario/email';

@Component({
  selector: 'app-clienteMisDirecciones',
  templateUrl: './clienteMisDirecciones.component.html',
  styleUrls: ['./clienteMisDirecciones.component.css']
})
export class ClienteMisDireccionesComponent implements OnInit {

  email: string;
  direcciones: Direccion[] = [];
  pago: string;
  nombre: string;
  numero: string;
  apto: string;
  calle: string;
  esquina: string;
  barrio: string; 
  direccion: Direccion;
  principal: boolean;
  marked = false;
   

  constructor(
    private clienteService: ClienteService,
    private tokenService: TokenService,
    private toastr : ToastrService, 
  ) { }

  ngOnInit() {
    this.cargarDirecciones();
    this.principal = false;

  }

  cargarDirecciones() {
    this.email = this.tokenService.getUsername();
    this.clienteService.getDirecciones(this.email).subscribe(
      data => {
        this.direcciones = data;
        
      },
      err => {
        console.log(err);
      }
    );
  }

  capturarPrincipal(e){
    this.principal= e.target.checked;
    
  }
  limpiarForm(){
    this.nombre = '';
    this.principal = false;
    this.calle = '';
    this.esquina = '';
    this.numero = '';
    this.apto = '',
    this.barrio = '';

  }

  registrarDireccion(){
    this.email = this.tokenService.getUsername();
    this.direccion = new Direccion(this.email, this.nombre, this.principal, this.calle, this.esquina, this.numero, this.apto,
      this.barrio);
      this.clienteService.registrarDireccion(this.direccion).subscribe(
        data=> {
          this.toastr.success('Dirreccion registrada con exito', '',{
            timeOut: 3000, positionClass: 'toast-top-center'
          });
          console.log(data);
            //this.router.navigate(['/misPedidos']);
            this.cargarDirecciones();
          },
          err=>{
              this.toastr.error( 'error', '',{
              timeOut: 3000, positionClass: 'toast-top-center',
            });
           console.log(err);
          }
        );
        this.limpiarForm();
      }
    }