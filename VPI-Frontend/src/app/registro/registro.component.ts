import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../service/auth.service';
import { TokenService } from '../service/token.service';
import { UsuarioNuevo } from '../models/usuario/usuario-nuevo';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-registro',
  templateUrl: './registro.component.html',
  styleUrls: ['./registro.component.css']
})
export class RegistroComponent implements OnInit {

 
  usuarioNuevo : UsuarioNuevo;
  email: string;
  nombre: string;
  apellido: string;
  password: string; 
  //roles : string[] =[];
  errMsj: string;
  isLogged = false;
  //rol : string;
  rol = "Cliente";

  constructor(
    private tokenService : TokenService,
    private authService : AuthService,
    private router : Router,
    private toastr : ToastrService
  ) { }

  ngOnInit() {
    if (this.tokenService.getToken()){
      this.isLogged = true;
     
    }
  }

  onRegister():void{
    this.usuarioNuevo = new UsuarioNuevo(this.nombre, this.apellido ,this.email, this.password, this.rol);
    this.authService.nuevo(this.usuarioNuevo).subscribe(
      data=> {
      this.toastr.success('Cuenta creada con exito', '',{
        timeOut: 3000, positionClass: 'toast-top-center'
      });
      console.log(data);
          
        this.router.navigate(['/login']);
      },
      err=>{
        this.errMsj = err.error;
        this.toastr.error(this.errMsj, '',{
          timeOut: 3000, positionClass: 'toast-top-center',
        });
        console.log(err);
      }
    );
  }

}
