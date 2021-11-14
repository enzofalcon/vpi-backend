import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { FooterComponent } from 'src/app/footer/footer.component';
import { NuevoMenu } from 'src/app/models/Restaurante/NuevoMenu';
import { AuthService } from 'src/app/service/auth.service';
import { TokenService } from 'src/app/service/token.service';

@Component({
  selector: 'app-crearMasMenus',
  templateUrl: './crearMasMenus.component.html',
  styleUrls: ['./crearMasMenus.component.css']
})
export class CrearMasMenusComponent implements OnInit {


  nuevoMenu : NuevoMenu;
  restaurante: string;
  nombre: string = '';
  categoria: string;
  promocion: boolean;
  descripcion: string = '';
  costo: number;
  descuento: number;
  imagen: string;
  foto: File;
  errMsj: string;
  isLogged = false;
  lista: string[]=[];
  opcionSeleccionado: string = '0';

  cantMenu: number;
  isPromo: boolean = false;

  constructor(
    private tokenService : TokenService,
    private authService : AuthService,
    private router : Router,
    private toastr : ToastrService
  ) { }

  ngOnInit() {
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
    
    this.promocion = false;
  }



  onRegisterMenu():void{
    this.restaurante = this.tokenService.getUsername();
    this.nuevoMenu = new NuevoMenu(this.restaurante, this.nombre, this.categoria, this.promocion, this.descripcion,
      this.costo, this.descuento, this.imagen);
      const formData = new FormData();
      formData.append('menuDto', JSON.stringify(this.nuevoMenu));
      formData.append('file',this.foto);
      sessionStorage.setItem('altaMenu', "true");
    this.authService.altaMenu(formData).subscribe(
      data=> {
      this.toastr.success('Menu creado con exito', '',{
        timeOut: 3000, positionClass: 'toast-top-center'
      });
      console.log(data);
      sessionStorage.setItem('altaMenu', "false");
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

  capturar() {
    this.categoria = this.opcionSeleccionado;
  }
  onChange(){
    if(this.isPromo==false)
      this.isPromo=true;
    else
    this.isPromo=false
  }

  limpiarForm(){
    this.restaurante = '';
    this.nombre = '';
    this.categoria= '';
    this.promocion = false;
    this.descripcion = '';
    this.costo = 0;
    this.descuento = 0;
    this.imagen = '';
    this.opcionSeleccionado = '0';
  }

  subirIcono(files) {

    let icono = <File>files[0];
    this.foto = icono;
    
  }
  

}
