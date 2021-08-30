package com.VPI.VPI.Controllers;

import com.VPI.VPI.Entities.UsuarioEntity;
import com.VPI.VPI.Security.Jwt.JwtUtil;
import com.VPI.VPI.Security.MyUserDetails;
import com.VPI.VPI.Security.UserDetailsServiceImpl;
import com.VPI.VPI.Services.UsuarioService;
import com.VPI.VPI.Views.JwtView;
import com.VPI.VPI.Views.LoginView;
import com.VPI.VPI.Views.NewUserView;
import io.swagger.annotations.Api;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.Principal;


@CrossOrigin()//accede desde cualquier url
@RequestMapping(value = "/auth")
@RestController
@Api( tags = "Auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    UsuarioService usuarioService;
    @Autowired
    private ModelMapper modelMapper;

    private UsuarioEntity mapToEntity(NewUserView newUserView)  {
       UsuarioEntity usuarioEntity = modelMapper.map(newUserView, UsuarioEntity.class);
       return usuarioEntity;
    }




    @PreAuthorize("authenticated")
    @GetMapping("/GetLogeado")
    public Principal user(Principal user) {
        return user;
    }


    @PostMapping("/CrearUsuario")
    public ResponseEntity<?> createUser (@Valid @RequestBody NewUserView usuario, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        if(usuarioService.existsByEmail(usuario.getEmail())){
            return new ResponseEntity(("El email ya se encuentra registrado"),HttpStatus.BAD_REQUEST);
        }

        UsuarioEntity usuarioEntity = mapToEntity(usuario);
         usuarioService.createUsuario(usuarioEntity);
        return new ResponseEntity(("Usuario guardado"), HttpStatus.CREATED);
    }


    @PostMapping("/Login")
    public ResponseEntity<JwtView> login(@Valid @RequestBody LoginView loginView, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return new ResponseEntity(("Campos erroneos"), HttpStatus.BAD_REQUEST);
        Authentication authentication =
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        loginView.getEmail(), loginView.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtil.generateToken(authentication);
        MyUserDetails my = (MyUserDetails) authentication.getPrincipal();
        JwtView jwtView = new JwtView(jwt, my.getUsername(), my.getAuthorities());

        return new ResponseEntity(jwtView, HttpStatus.OK);

    }

}
