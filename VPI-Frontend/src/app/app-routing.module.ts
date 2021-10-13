import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { IndexComponent } from './index/index.component';
import { LoginComponent } from './auth/login/login.component';
import { RegistroComponent } from './registro/registro.component';
import { GuardService as guard} from './service/guard/guard.service';
import { AdminComponent } from './admin/admin.component';
import { SendEmailComponent } from './changePassword/send-email/send-email.component';
import { ChangePasswordComponent } from './changePassword/change-password/change-password.component';
import { LoginPantallaComponent } from './Pantallas/login-pantalla/login-pantalla.component';
import { ResetPassPantallaComponent } from './Pantallas/resetPass-Pantalla/resetPass-Pantalla.component';
import { RegistroPantallaComponent } from './Pantallas/registro-pantalla/registro-pantalla.component';
import { RegistroAdminPantallaComponent } from './Pantallas/registroAdmin-Pantalla/registroAdmin-Pantalla.component';
import { ClienteRestaurantesComponent } from './Cliente/clienteRestaurantes/clienteRestaurantes.component';
import { RestauranteMenuComponent } from './Pantallas/Cliente/restaurante-menu/restaurante-menu.component';
import { AltaMenuComponent } from './Restaurante/Menus/altaMenu/altaMenu.component';



const routes: Routes = [
  /*pantallas*/ 
  {path: 'login-pantalla', component: LoginPantallaComponent},
  {path: 'resetPass-pantalla', component: ResetPassPantallaComponent},
  {path: 'registro-pantalla', component: RegistroPantallaComponent},
  {path: 'registroAdmin-pantalla', component: RegistroAdminPantallaComponent},
  {path: 'clienteHome', component: ClienteRestaurantesComponent},
  {path: 'clienteHome/menu', component: RestauranteMenuComponent},

  
  /****/
  {path: '', component: IndexComponent},
  {path: 'login', component: LoginComponent},
  {path: 'registro', component: RegistroComponent},
  {path: 'changePassword/:tokenPassword', component: ChangePasswordComponent},
  {path: 'altaMenu', component: AltaMenuComponent},
  {path: 'admin', component: AdminComponent, canActivate: [guard], data:{expectedRol: ['Admin']}},
  {path: 'clienteRestaurante', component: ClienteRestaurantesComponent, canActivate: [guard], data:{expectedRol: ['Cliente']}},
  {path: '**', redirectTo: '', pathMatch: 'full'}
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
