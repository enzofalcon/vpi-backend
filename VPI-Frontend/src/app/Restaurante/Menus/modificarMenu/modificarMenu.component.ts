import { Component, OnInit } from '@angular/core';
import { Menu } from '../../../models/Restaurante/Menu';
import { RestauranteService } from '../../../service/Restaurante/restaurante.service';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-modificarMenu',
  templateUrl: './modificarMenu.component.html',
  styleUrls: ['./modificarMenu.component.css']
})
export class ModificarMenuComponent implements OnInit {

  menu: Menu;
  costo: number;
  ready: boolean = false;
  nombre: string = '';
  descripcion: string = '';
  descuento: number;
  promocion: boolean;
  isPromo: boolean;
  lista: string[]=[];
  opcionSeleccionado: string;
  categoria: string;
  foto: string;

  constructor(
    private restauranteService: RestauranteService,
    private toastr: ToastrService,
  ) { }

  ngOnInit() {
    this.cargarMenu();
    this.lista.push("Pizza")
    this.lista.push("Sushi")
    this.lista.push("Empanadas")
    this.lista.push("Saludable")
    this.lista.push("Hamburguesas")
    this.lista.push("Milanesas")
    this.lista.push("Helados")
    this.lista.push("Postres")
    this.lista.push("Vegetariana")
    this.lista.push("Italiana")
    this.lista.push("Pastas")
    this.lista.push("Chivito")
    this.lista.push("Panadería")
    this.lista.push("Parrilla")
    this.lista.push("Vegano")
    this.lista.push("Celiaco")
    this.lista.push("Otros")
  }

  cargarMenu(){
    var array = localStorage.getItem('Menu');
    this.menu = JSON.parse(array);
    this.ready = true;
    this.isPromo = this.menu.promocion;
    
   }

  
  onChange(){
    if(this.isPromo==false)
      this.isPromo=true;
    else
    this.isPromo=false
  }

  modificar(){
    if(this.nombre === ''){
      this.nombre = this.menu.nombre;
    }
    if(this.categoria == undefined){
      this.categoria = this.menu.categoria;
    }
    if(this.descripcion === ''){
      this.descripcion = this.menu.descripcion;
    }
    if(this.costo == undefined){
      this.costo = this.menu.costo;
    }
    if(this.descuento == undefined){
      this.descuento = this.menu.descuento;
    }
    if(this.foto == undefined){
      this.foto = this.menu.imagen;
    }
    this.menu = new Menu(this.menu.idMenu, this.nombre, this.categoria, this.isPromo, this.descripcion, this.costo,
      this.descuento, this.foto, this.menu.restaurante);
      this.restauranteService.modificarMenu(this.menu).subscribe(
        data=> {
        this.toastr.success('Menu modificado con exito', '',{
          timeOut: 3000, positionClass: 'toast-top-center'
        });
        console.log(data);
        sessionStorage.setItem('altaMenu', "false"); 
        },
        err=>{
            this.toastr.error(err, '',{
            timeOut: 3000, positionClass: 'toast-top-center',
          });
          console.log(err);
        }
      );
    }

  

  capturar() {
    this.categoria = this.opcionSeleccionado;
  }

}
