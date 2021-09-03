package com.VPI.VPI.Jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JwtService {
    public static final String BEARER = "Bearer ";

    private static final  String USER = "user";
    private static final  String ROLES = "roles";
    private static final  String ISSUER = "vpi";//empresa
    private static final  int EXPIRES_IN_MILLISECOND = 3600000; //1 hora
    private static final  String SECRET = "clave-secreta-test";//ver como hacerlo con variable de entorno



    public String createToken(String user, List<String> roels){
        return JWT.create()
                .withIssuer(ISSUER)
                .withIssuedAt(new Date())
                .withNotBefore(new Date())//fecha actual
                .withExpiresAt(new Date(System.currentTimeMillis()+ EXPIRES_IN_MILLISECOND))
                .withClaim(USER, user)
                .withArrayClaim(ROLES, roels.toArray(new String[0]))
                .sign(Algorithm.HMAC256(SECRET));
    }
    public boolean isBearer(String  authorizacion){
        return  authorizacion !=null && authorizacion.startsWith(BEARER)
                && authorizacion.split("\\.").length == 3;
    }



}
