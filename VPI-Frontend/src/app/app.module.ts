import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';


import { HttpClientModule } from '@angular/common/http';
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



@NgModule({
  declarations: [				
    AppComponent,
    LoginComponent,
    RegistroComponent,
      MenuComponent,
      IndexComponent,
      AdminComponent,
      ChangePasswordComponent,
      SendEmailComponent
      
      
   ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    BrowserAnimationsModule,
    ToastrModule.forRoot(),
    HttpClientModule,
    FormsModule
  ],
  providers: [interceptorProvider],
  bootstrap: [AppComponent]
})
export class AppModule { }
