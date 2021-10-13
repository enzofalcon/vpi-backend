import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';


import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { FormsModule } from '@angular/forms';


import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { ToastrModule } from 'ngx-toastr';
import { MenuComponent } from './menu/menu.component';
import { IndexComponent } from './index/index.component';
import { LoginComponent } from './auth/login/login.component';
import { RegistroComponent } from './registro/registro.component';
import { TokenService } from './service/token.service';
import { AuthService } from './service/auth.service';
import { InterceptorService, interceptorProvider } from './service/interceptor/interceptor.service';
import { AdminComponent } from './admin/admin.component';
import { ChangePasswordComponent } from './changePassword/change-password/change-password.component';
import { SendEmailComponent } from './changePassword/send-email/send-email.component';
import { LoginPantallaComponent } from './Pantallas/login-pantalla/login-pantalla.component';
import { MenuPantallaComponent } from './Pantallas/menu-pantalla/menu-pantalla.component';
import { ResetPassPantallaComponent } from './Pantallas/resetPass-Pantalla/resetPass-Pantalla.component';
import { RegistroPantallaComponent } from './Pantallas/registro-pantalla/registro-pantalla.component';
import { RegistroAdminPantallaComponent } from './Pantallas/registroAdmin-Pantalla/registroAdmin-Pantalla.component';
import { ClienteRestaurantesComponent } from './Cliente/clienteRestaurantes/clienteRestaurantes.component';
import { FooterComponent } from './Pantallas/footer/footer.component';
import { RestauranteMenuComponent } from './Pantallas/Cliente/restaurante-menu/restaurante-menu.component';
import { AltaMenuComponent } from './Restaurante/Menus/altaMenu/altaMenu.component';





@NgModule({
  declarations: [				
    AppComponent,
    LoginComponent,
    RegistroComponent,
      MenuComponent,
      IndexComponent,
      AdminComponent,
      ChangePasswordComponent,
      SendEmailComponent,
      LoginPantallaComponent,
      MenuPantallaComponent,
      ResetPassPantallaComponent,
      RegistroPantallaComponent,
      RegistroAdminPantallaComponent,
      ClienteRestaurantesComponent,
      FooterComponent,
      RestauranteMenuComponent,
      AltaMenuComponent
      
      
      
      
   ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    BrowserAnimationsModule,
    ToastrModule.forRoot(),
    HttpClientModule,
    FormsModule
  ],
  providers: [ interceptorProvider],
  bootstrap: [AppComponent]
})
export class AppModule { }
