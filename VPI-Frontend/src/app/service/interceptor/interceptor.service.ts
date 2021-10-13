import { HttpEvent, HttpHandler, HttpInterceptor, HttpRequest, HTTP_INTERCEPTORS, HttpResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { TokenService } from '../token.service';

@Injectable
({
  providedIn: 'root'
})

export class InterceptorService implements HttpInterceptor{

constructor(private tokenService: TokenService) { }
private AUTH_HEADER = "Authorization";

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    let intReq = req;
    const token = this.tokenService.getToken();
    
    if(token==null){
      intReq = req.clone({ setHeaders: {
        'Authorization': `Bearer ${token}`
    },
    withCredentials: true
}); } 
    return next.handle(intReq);

  }
 /* httpOptions = {
    headers: new HttpHeaders({
      'Content-Type':  'application/json',
      Authorization: 'Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJwZXRlci0xMjZAaG90bWFpbC5jb20iLCJleHAiOjE2MzQxMjczMzh9._sr_QlKyIWmB_uimwg5wCSN7whIpZMQ486YKi1C7YQQ'
    })
  };*/

}

export const interceptorProvider = [{ provide: HTTP_INTERCEPTORS, useClass: InterceptorService, multi: true}];
