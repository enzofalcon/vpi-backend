import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRouteSnapshot, ActivatedRoute } from '@angular/router';
import { Restaurante } from 'src/app/models/Restaurante/Restaurante';
import { AuthService } from 'src/app/service/auth.service';
import { TokenService } from 'src/app/service/token.service';
import { environment } from 'src/environments/environment';
import { ClienteService } from '../../service/Cliente/cliente.service';

@Component({
  selector: 'app-clienteRestaurantes',
  templateUrl: './clienteRestaurantes.component.html',
  styleUrls: ['./clienteRestaurantes.component.css']
})
export class ClienteRestaurantesComponent implements OnInit {

  s3Url: string = environment.s3url;

  restaurantes: Restaurante[] = [];
  email: string;
  cantDir: number;

  constructor(
    private clienteService: ClienteService, 
    private router : Router,
    private activatedRoute : ActivatedRoute,
    private tokenService : TokenService,
    ) { }

  ngOnInit() {

    this.cantDirecciones();
    this.cargarRestaurantes();
    

  }


  cargarRestaurantes(): void {
    this.clienteService.getAllRestaurantes().subscribe(
      data => {
        this.restaurantes = data;
        console.log(data)
      },
      err => {
        console.log(err);
      }
    );
  }

  menus(nombreRest: string):void{
    this.router.navigate(['/clienteRestaurante/',nombreRest]);
  }

  cantDirecciones(){
    this.email = this.tokenService.getUsername();
    this.clienteService.getCantDirecciones(this.email).subscribe(
        data => {
          this.cantDir = data;
          if(this.cantDir==0){
            this.router.navigate(['/misDirecciones']);
          }
            
        },
        err => {
          console.log(err);
        }
      );
     

    }

    

}