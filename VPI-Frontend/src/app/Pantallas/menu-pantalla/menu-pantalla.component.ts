import { Component, OnInit } from '@angular/core';
import { TokenService } from 'src/app/service/token.service';

@Component({
  selector: 'app-menu-pantalla',
  templateUrl: './menu-pantalla.component.html',
  styleUrls: ['./menu-pantalla.component.scss']
})
export class MenuPantallaComponent implements OnInit {

  isLogged = false;
  isAdmin = false;
  roles : string[];


  constructor(private tokenService: TokenService/*, private toastr: ToastrService*/) { }

  ngOnInit() {
    if(this.tokenService.getToken()){
      this.isLogged = true;
    }else{
      this.isLogged = false;
    }

    this.roles = this.tokenService.getAuthorities();
    this.roles.forEach( rol=>{
      if(rol === 'Admin'){
        this.isAdmin = true; 
      }
    })

    
  }

  onLogOut(): void{
    this.tokenService.logOut();
    window.location.reload();
  }

}