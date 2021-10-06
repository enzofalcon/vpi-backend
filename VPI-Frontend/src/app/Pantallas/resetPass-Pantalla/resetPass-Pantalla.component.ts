import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { ChangePass } from 'src/app/models/usuario/changePass';
import { EmailPasswordService } from 'src/app/service/email-password.service';

@Component({
  selector: 'app-resetPass-Pantalla',
  templateUrl: './resetPass-Pantalla.component.html',
  styleUrls: ['./resetPass-Pantalla.component.css']
})
export class ResetPassPantallaComponent implements OnInit {

  password: string;
  confirmarPassword: string;
  tokenPassword: string;

  dto: ChangePass;

  constructor(
    private emailPasswordService: EmailPasswordService,
    private toastrService: ToastrService,
    private router: Router,
   // private activatedRoute : ActivatedRoute
  ) { }

  ngOnInit() {
  }

  onChangePass():void{
    if(this.password !== this.confirmarPassword){
      this.toastrService.error('Las contraseñas no coinciden' , '',{
        timeOut: 3000, positionClass: 'toast-top-center',
      });
      return;
    }
   // this.tokenPassword = this.activatedRoute.snapshot.params.tokenPassword;
    this.dto = new ChangePass(this.password, this.confirmarPassword, this.tokenPassword);
    this.emailPasswordService.changePasswords(this.dto).subscribe(
      data =>{
        this.toastrService.success('contraseña cambiada', '', {
          timeOut : 3000 , positionClass: 'toast-top-center',
        });
        console.log(data);
        this.router.navigate(['/login'])
      },
      err => {
        this.toastrService.error(err.error , '',{
          timeOut: 3000, positionClass: 'toast-top-center',
        });
        console.log(err);
      }
    );
    

  }

}
