import { Component, OnInit } from '@angular/core';
import { TokenService } from '../../service/token.service';
import { RestauranteService } from '../../service/Restaurante/restaurante.service';
import { ToastrService } from 'ngx-toastr';
import { Reclamo } from 'src/app/models/Reclamo/Reclamo';
import { AceptaReclamo } from '../../models/Reclamo/AceptaReclamo';
import { RechazaReclamo } from '../../models/Reclamo/RechazaReclamo copy';

@Component({
  selector: 'app-restauranteReclamos',
  templateUrl: './restauranteReclamos.component.html',
  styleUrls: ['./restauranteReclamos.component.css']
})
export class RestauranteReclamosComponent implements OnInit {

  email: string;
  reclamos: Reclamo[] = [];
  reclamoSeleccionado: Reclamo;
  aceptReclamo: AceptaReclamo;
  comentario: string;
  rechazaReclamo: RechazaReclamo;

  constructor(
    private tokenService: TokenService,
    private restauranteService: RestauranteService,
    private toastr: ToastrService,
  ) {
   
   }

  ngOnInit() {
    this.listarReclamos();
  }


  listarReclamos(){
    this.email = this.tokenService.getUsername();         
    this.restauranteService.getReclamos(this.email).subscribe(
      data=> {    
        this.reclamos = data;
        },
        err=>{
          
         console.log(err);
        }
      );
    }

  seleccionar(){

  }

  aceptarReclamo(reclamo: Reclamo){
    this.reclamoSeleccionado = reclamo;
    this.aceptReclamo = new AceptaReclamo( this.reclamoSeleccionado.idReclamo, this.reclamoSeleccionado.tipo);
          
    this.restauranteService.aceptarReclamo(this.aceptReclamo).subscribe(
      data=> {
        this.toastr.success('Reclamo aceptado con exito', '',{
          timeOut: 3000, positionClass: 'toast-top-center'
        });
        console.log(data);
        this.listarReclamos();
        },
        err=>{
            this.toastr.error( 'error', '',{
            timeOut: 3000, positionClass: 'toast-top-center',
          });
         console.log(err);
        }
      );
    }


    rechazarReclamo(reclamo: Reclamo){
      this.reclamoSeleccionado = reclamo;
      this.rechazaReclamo = new RechazaReclamo( this.reclamoSeleccionado.idReclamo, this.comentario);
            
      this.restauranteService.rechazarReclamo(this.rechazaReclamo).subscribe(
        data=> {
          this.toastr.success('Reclamo rechazado con exito', '',{
            timeOut: 3000, positionClass: 'toast-top-center'
          });
          console.log(data);
          this.listarReclamos();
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
