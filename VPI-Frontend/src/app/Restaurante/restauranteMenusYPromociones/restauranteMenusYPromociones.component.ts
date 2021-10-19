import { Component, OnInit } from '@angular/core';
import { Agregado } from '../../models/Restaurante/Agregado';
import { ToastrService } from 'ngx-toastr';
import { TokenService } from '../../service/token.service';
import { RestauranteService } from '../../service/Restaurante/restaurante.service';

@Component({
  selector: 'app-restauranteMenusYPromociones',
  templateUrl: './restauranteMenusYPromociones.component.html',
  styleUrls: ['./restauranteMenusYPromociones.component.css']
})
export class RestauranteMenusYPromocionesComponent implements OnInit {

  nombre: string;
  precio: number;
  agregado: Agregado;
  idRestaurante: string;
  idAgregado: number;
  errMsj: any;

  constructor(
    private tokenService: TokenService,
    private reatauranteService: RestauranteService,
    private toastr: ToastrService 
  ) { }

  ngOnInit() {
  }

  altaAgregado(){
    this.idRestaurante = this.tokenService.getUsername();
    this.agregado = new Agregado(this.idRestaurante, this.idAgregado, this.nombre, this.precio);
    this.reatauranteService.crearAgregado(this.agregado).subscribe(
      data=> {
      this.toastr.success('Agregado creado con exito', '',{
        timeOut: 3000, positionClass: 'toast-top-center'
      });
      console.log(data);
      this.limpiarForm();        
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

limpiarForm(){
  this.nombre = '';
  this.precio = 0;
}

}
