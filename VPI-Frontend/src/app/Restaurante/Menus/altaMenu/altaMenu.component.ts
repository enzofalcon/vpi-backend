import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { AuthService } from 'src/app/service/auth.service';
import { TokenService } from 'src/app/service/token.service';
import { NuevoMenu } from '../../../models/Restaurante/NuevoMenu';

@Component({
  selector: 'app-altaMenu',
  templateUrl: './altaMenu.component.html',
  styleUrls: ['./altaMenu.component.scss']
})
export class AltaMenuComponent implements OnInit {

  
  nuevoMenu : NuevoMenu;
  restaurante: string;
  nombre: string;
  categoria: string;
  promocion: boolean;
  descripcion: string;
  costo: number;
  descuento: number;
  imagen: string;

  errMsj: string;
  isLogged = false;
  lista: string[]=[];
  opcionSeleccionado: string  = '0';
  verSeleccion: string        = '';
  capturado: string;
  cliente: boolean = true;
 

  constructor(
    private tokenService : TokenService,
    private authService : AuthService,
    private router : Router,
    private toastr : ToastrService
  ) { }

  ngOnInit() {
   /* if (this.tokenService.getToken()){
      this.isLogged = true;     
    }*/
    this.lista.push("Pizza")
    this.lista.push("Sushi")
    this.lista.push("Empanadas")
    this.lista.push("Saludable")
    this.lista.push("Hamburguesas")
    this.lista.push("Milanesas")
    this.lista.push("Helados")
    this.lista.push("Postres")
    this.lista.push("Vegetariana")
    this.lista.push("Italiana")
    this.lista.push("Pastas")
    this.lista.push("Chivito")
    this.lista.push("Panadería")
    this.lista.push("Parrilla")
    this.lista.push("Vegano")
    this.lista.push("Celiaco")
    this.lista.push("Otros")
    
    this.promocion = false;
    this.restaurante = localStorage.getItem('idResturante')
    
  }


  onRegisterMenu():void{
    this.nuevoMenu = new NuevoMenu(this.restaurante, this.nombre, this.categoria, this.promocion, this.descripcion,
      this.costo, this.descuento, this.imagen);
    this.authService.altaMenu(this.nuevoMenu).subscribe(
      data=> {
      this.toastr.success('Menu creado con exito', '',{
        timeOut: 3000, positionClass: 'toast-top-center'
      });
      console.log(data);
          
        this.router.navigate(['/menu']);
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

  capturar() {
    this.categoria = this.opcionSeleccionado;
    

  }
}
