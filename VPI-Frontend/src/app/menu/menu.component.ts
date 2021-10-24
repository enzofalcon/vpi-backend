import { Component, OnInit } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { TokenService } from '../service/token.service';
import { Restaurante } from 'src/app/models/Restaurante/Restaurante';
import { RestauranteService } from '../service/Restaurante/restaurante.service';
import { AbrirCerrar } from '../models/Restaurante/AbrirCerrar';
import { environment } from 'src/environments/environment';

@Component({
  selector: 'app-menu',
  templateUrl: './menu.component.html',
  styleUrls: ['./menu.component.css']
})
export class MenuComponent implements OnInit {

  s3Url: string = environment.s3url;
  fotostring: string = sessionStorage.getItem('fotoPerfil')

  isLogged = false;
  isCliente = false;
  roles : string[];
  abierto : boolean;
  email : string;
  abrirCerrar: AbrirCerrar;
  

  foto: string;

  constructor(
    private tokenService: TokenService,
    private restauranteService: RestauranteService,
    private toastr : ToastrService,

    ) { }

  ngOnInit() {
    if(this.tokenService.getToken()){
      this.isLogged = true;
    }else{
      this.isLogged = false;
    }

   this.roles = this.tokenService.getAuthorities();
    this.roles.forEach( rol=>{
      if(rol === 'Cliente'){
        this.isCliente = true; 
      }
    })

    if(!this.isCliente){
      this.isAbierto();
    }
    
    
  }

  onLogOut(): void{
    this.tokenService.logOut();
    window.location.reload();
  }

  isAbierto(){
    this.email = this.tokenService.getUsername();
    this.restauranteService.idAbierto(this.email).subscribe(
      data => {
        this.abierto = data;
      },
      err => {
        console.log(err);
      }
    );
  }

  abrirLocal(){
    this.abierto = true;
    this.abrirCerrar = new AbrirCerrar(this.email, this.abierto);
          
    this.restauranteService.abrirCerrarRest(this.abrirCerrar).subscribe(
      data=> {
        
        this.toastr.success('Local abierto', '',{
          timeOut: 3000, positionClass: 'toast-top-center'
        });
            
        },
        err=>{
          this.toastr.error( 'error', '',{
            timeOut: 3000, positionClass: 'toast-top-center',
          });
         console.log(err);
        }
      );
    }

  

  cerrarLocal(){
    this.abierto = false;
    this.abrirCerrar = new AbrirCerrar(this.email, this.abierto);
          
    this.restauranteService.abrirCerrarRest(this.abrirCerrar).subscribe(
      data=> {
       
        this.toastr.success('Local cerrado', '',{
          timeOut: 3000, positionClass: 'toast-top-center'
        });
           
        },
        err=>{
            this.toastr.error( 'error', '',{
            timeOut: 3000, positionClass: 'toast-top-center',
          });
         console.log(err);
        }
      );
    }

  

  

}
