import { Component, OnInit } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { TokenService } from '../service/token.service';

@Component({
  selector: 'app-menu',
  templateUrl: './menu.component.html',
  styleUrls: ['./menu.component.css']
})
export class MenuComponent implements OnInit {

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
