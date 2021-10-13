import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { UsuarioNuevo } from '../models/usuario/usuario-nuevo';
import { Observable } from 'rxjs';
import { UsuarioLogin } from '../models/usuario/usuario-login';
import { JwtDto } from '../models/usuario/jwt-dto';
import { NuevoCliente } from '../models/Cliente/NuevoCliente';
import { NuevoRestaurante } from '../models/Restaurante/NuevoRestaurante';
import { NuevoMenu } from '../models/Restaurante/NuevoMenu';
import { Restaurante } from '../models/Restaurante/Restaurante';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  authURL = 'http://localhost:8282/auth/'
  authURL2 = 'http://localhost:8282/cliente/'

constructor(private httpClient: HttpClient) { }

public nuevo(usuarioNuevo: UsuarioNuevo): Observable<UsuarioNuevo>{
  return this.httpClient.post<UsuarioNuevo>(this.authURL + 'CrearUsuario', usuarioNuevo);
}

public registroCliente(nuevoCliente: NuevoCliente): Observable<NuevoCliente>{
  return this.httpClient.post<NuevoCliente>(this.authURL + 'RegistroCliente', nuevoCliente);
}

public login(usuarioLogin: UsuarioLogin): Observable<JwtDto>{
  return this.httpClient.post<JwtDto>(this.authURL + 'Login', usuarioLogin);
}

public registroRestaurante(nuevoRestaurante: NuevoRestaurante): Observable<NuevoRestaurante>{
  return this.httpClient.post<NuevoRestaurante>(this.authURL + 'RegistroRestaurante', nuevoRestaurante);
}

public altaMenu(nuevoMenu: NuevoMenu): Observable<NuevoMenu>{
  return this.httpClient.post<NuevoMenu>(this.authURL + 'altaMenu', nuevoMenu);
}




}
