package com.VPI.VPI.Security.Jwt;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//comprueba si hay un token valido
@Component
public class JwtEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest httpServletReq, HttpServletResponse httpServletRes,
                         AuthenticationException e) throws IOException, ServletException {
        httpServletRes.sendError(HttpServletResponse.SC_UNAUTHORIZED, "No autorizado");


    }
}
