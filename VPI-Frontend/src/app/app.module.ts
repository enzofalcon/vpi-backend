import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';


import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';


import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { ToastrModule } from 'ngx-toastr';
import { MenuComponent } from './menu/menu.component';
import { IndexComponent } from './index/index.component';
import { LoginComponent } from './auth/login/login.component';
import { RegistroComponent } from './registro/registro.component';
import { TokenService } from './service/token.service';
import { AuthService } from './service/auth.service';
import { InterceptorService, interceptorProvider } from './service/interceptor/interceptor.service';
import { ChangePasswordComponent } from './changePassword/change-password/change-password.component';
import { SendEmailComponent } from './changePassword/send-email/send-email.component';
import { ClienteRestaurantesComponent } from './Cliente/clienteRestaurantes/clienteRestaurantes.component';
import { AltaMenuComponent } from './Restaurante/Menus/altaMenu/altaMenu.component';
import { MenusRestauranteComponent } from './Cliente/clienteRestaurantes/MenusRestaurante/MenusRestaurante.component';
import { FooterComponent } from './footer/footer.component';
import { ClienteMisPedidosComponent } from './Cliente/clienteRestaurantes/MisPedidos/clienteMisPedidos/clienteMisPedidos.component';
import { MdbAccordionModule } from 'mdb-angular-ui-kit/accordion';
import { MdbCarouselModule } from 'mdb-angular-ui-kit/carousel';
import { MdbCheckboxModule } from 'mdb-angular-ui-kit/checkbox';
import { MdbCollapseModule } from 'mdb-angular-ui-kit/collapse';
import { MdbDropdownModule } from 'mdb-angular-ui-kit/dropdown';
import { MdbFormsModule } from 'mdb-angular-ui-kit/forms';
import { MdbModalModule } from 'mdb-angular-ui-kit/modal';
import { MdbPopoverModule } from 'mdb-angular-ui-kit/popover';
import { MdbRadioModule } from 'mdb-angular-ui-kit/radio';
import { MdbRangeModule } from 'mdb-angular-ui-kit/range';
import { MdbRippleModule } from 'mdb-angular-ui-kit/ripple';
import { MdbScrollspyModule } from 'mdb-angular-ui-kit/scrollspy';
import { MdbTabsModule } from 'mdb-angular-ui-kit/tabs';
import { MdbTooltipModule } from 'mdb-angular-ui-kit/tooltip';
import { MdbValidationModule } from 'mdb-angular-ui-kit/validation';







@NgModule({
  declarations: [				
    AppComponent,
    LoginComponent,
    RegistroComponent,
      MenuComponent,
      IndexComponent,
      ChangePasswordComponent,
      SendEmailComponent,
      ClienteRestaurantesComponent,
      AltaMenuComponent,
      MenuComponent,
      MenusRestauranteComponent,
      ClienteMisPedidosComponent,
      FooterComponent
      
      
      
      
   ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    BrowserAnimationsModule,
    ToastrModule.forRoot(),
    HttpClientModule,
    FormsModule,
    ReactiveFormsModule,
    MdbAccordionModule,
    MdbCarouselModule,
    MdbCheckboxModule,
    MdbCollapseModule,
    MdbDropdownModule,
    MdbFormsModule,
    MdbModalModule,
    MdbPopoverModule,
    MdbRadioModule,
    MdbRangeModule,
    MdbRippleModule,
    MdbScrollspyModule,
    MdbTabsModule,
    MdbTooltipModule,
    MdbValidationModule
  ],
  providers: [ interceptorProvider],
  bootstrap: [AppComponent]
})
export class AppModule { }
