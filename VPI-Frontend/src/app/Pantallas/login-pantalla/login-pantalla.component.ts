import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-login-pantalla',
  templateUrl: './login-pantalla.component.html',
  styleUrls: ['./login-pantalla.component.scss']
})
export class LoginPantallaComponent implements OnInit {

  resetearPass = false;
  constructor() { }

  ngOnInit() {
  }

  ResetPass():void{
    this.resetearPass = true;
  }

}
