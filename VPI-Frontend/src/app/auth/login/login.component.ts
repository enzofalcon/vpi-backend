import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/service/auth.service';
import { TokenService } from '../../service/token.service';
import { Router } from '@angular/router';
import { UsuarioLogin } from 'src/app/models/usuario/usuario-login';
import { ToastrService } from 'ngx-toastr';



@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

  isLogged = false;
  usuarioLogin : UsuarioLogin;
  email: string;
  password: string; 
  roles : string[] =[];
  errMsj: string;
  resetearPass = false;

  constructor(
    private tokenService : TokenService,
    private authService : AuthService,
    private router : Router,
    private toastr : ToastrService
  ) { }


  ngOnInit() {
    if (this.tokenService.getToken()){
      this.isLogged = true;
      this.roles = this.tokenService.getAuthorities();
    }
  }

  onLogin():void{
    this.usuarioLogin = new UsuarioLogin(this.email, this.password);
    this.authService.login(this.usuarioLogin).subscribe(
      data=> {
        this.isLogged = true;
        
        this.tokenService.setToken(data.token);
        this.tokenService.setUsername(data.email);
        this.tokenService.setAuthorities(data.authorities);
        this.roles = data.authorities;
        this.toastr.success('Va pa i '+ data.email, '',{
          timeOut: 3000, positionClass: 'toast-top-center',
        });
        this.router.navigate(['/']);
        console.log(data);
      },
      err=>{
        this.isLogged = false;
       
       
        this.toastr.error('Usuario o password incorrectos', 'Error:',{
          timeOut: 3000, positionClass: 'toast-top-center',
        });
        console.log(err.error);
      }
    );
  }
  ResetPass():void{
    this.resetearPass = true;
  }

}




