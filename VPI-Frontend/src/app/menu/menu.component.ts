import { Component, OnInit } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { TokenService } from '../service/token.service';
import { Restaurante } from 'src/app/models/Restaurante/Restaurante';
import { RestauranteService } from '../service/Restaurante/restaurante.service';

@Component({
  selector: 'app-menu',
  templateUrl: './menu.component.html',
  styleUrls: ['./menu.component.css']
})
export class MenuComponent implements OnInit {

  isLogged = false;
  isCliente = false;
  roles : string[];
  abierto : boolean;
  email : string;


  constructor(
    private tokenService: TokenService,
    private restauranteService: RestauranteService,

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

  

}
