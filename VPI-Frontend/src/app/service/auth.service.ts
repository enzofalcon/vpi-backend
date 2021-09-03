import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { UsuarioNuevo } from '../models/usuario/usuario-nuevo';
import { Observable } from 'rxjs';
import { UsuarioLogin } from '../models/usuario/usuario-login';
import { JwtDto } from '../models/usuario/jwt-dto';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  authURL = 'http://localhost:8282/auth/'

constructor(private httpClient: HttpClient) { }

public nuevo(usuarioNuevo: UsuarioNuevo): Observable<UsuarioNuevo>{
  return this.httpClient.post<UsuarioNuevo>(this.authURL + 'CrearUsuario', usuarioNuevo);
}

public login(usuarioLogin: UsuarioLogin): Observable<JwtDto>{
  return this.httpClient.post<JwtDto>(this.authURL + 'Login', usuarioLogin);
}

}
