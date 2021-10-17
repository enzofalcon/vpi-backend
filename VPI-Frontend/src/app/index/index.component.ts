import { Component, OnInit } from '@angular/core';
import { TokenService } from '../service/token.service';
import { FooterComponent } from '../footer/footer.component';

@Component({
  selector: 'app-index',
  templateUrl: './index.component.html',
  styleUrls: ['./index.component.css']
})
export class IndexComponent implements OnInit {

  isCliente = false;
  isLogged = false;
  email = ''; 
  roles : string[];

  constructor(private tokenService: TokenService) { }

  ngOnInit() {
    if(this.tokenService.getToken()){
      this.isLogged = true;
      this.email = this.tokenService.getUsername();
    }else{
      this.isLogged = false;
      this.email = '';
    }

    this.roles = this.tokenService.getAuthorities();
    this.roles.forEach( rol=>{
      if(rol === 'Cliente'){
        this.isCliente = true; 
      }
    })
  }

}