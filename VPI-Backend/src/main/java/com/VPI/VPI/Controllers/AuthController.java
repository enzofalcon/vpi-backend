package com.VPI.VPI.Controllers;

import com.VPI.VPI.Entities.UsuarioEntity;
import com.VPI.VPI.Security.Jwt.JwtUtil;
import com.VPI.VPI.Security.MyUserDetails;
import com.VPI.VPI.Security.UserDetailsServiceImpl;
import com.VPI.VPI.Services.EmailService;
import com.VPI.VPI.Services.UsuarioService;
import com.VPI.VPI.Views.*;
import io.swagger.annotations.Api;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.Principal;
import java.util.Optional;
import java.util.UUID;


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
    @Autowired
    private EmailService emailService;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Value("${spring.mail.username}")
    private String mailFrom;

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
        return new ResponseEntity(HttpStatus.OK);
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

    @GetMapping("/email")
    public ResponseEntity<?> sendEmail(){
        emailService.sendMail();
        return new ResponseEntity("Correo enviado con exito", HttpStatus.OK);
    }

    @PostMapping("/recuperarContraseña")
    public ResponseEntity<?> sendEmailTemplate(@RequestBody EmailView emailView){
        Optional<UsuarioEntity> usuarioOpt = usuarioService.findByEmail(emailView.getMailTo());
        if(!usuarioOpt.isPresent())
            return new ResponseEntity("No existe nigun usuario con el correo ingresado", HttpStatus.NOT_FOUND);

        UsuarioEntity usuario = usuarioOpt.get();
        emailView.setMailFrom(mailFrom);
        emailView.setMailTo(usuario.getEmail());
        emailView.setSubject("Cambio de contraseña");
        emailView.setUserName(usuario.getNombre());
        UUID uuid = UUID.randomUUID();
        String tokenPassword = uuid.toString();
        emailView.setTokenPassword(tokenPassword);
        usuario.setTokenPassWord(tokenPassword);
        usuarioService.createUsuario(usuario);
        emailService.sendEmailTemplate(emailView);
        return new ResponseEntity("Correo enviado con exito", HttpStatus.OK);
    }

    @PostMapping("/changePassword")
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePassView changePassView, BindingResult bindingResult){
        if (bindingResult.hasErrors())
            return new ResponseEntity("Campos mal ingresados", HttpStatus.BAD_REQUEST);
        if(!changePassView.getPassword().equals(changePassView.getConfirmPass()))
            return new ResponseEntity("Las contraseñas no coinciden", HttpStatus.BAD_REQUEST);
        Optional<UsuarioEntity>  usuarioOpt = usuarioService.findByTokenPassword(changePassView.getTokenPassword());
        if(!usuarioOpt.isPresent())
            return new ResponseEntity("No existe ningun usuario con estas credenciales", HttpStatus.NOT_FOUND);

        UsuarioEntity usuario = usuarioOpt.get();
        //String newPassword = passwordEncoder.encode(changePassView.getPassword());
        usuario.setPassWord(changePassView.getPassword());
        usuario.setTokenPassWord(null);
        usuarioService.createUsuario(usuario);

        return new ResponseEntity("Contraseña actualizada", HttpStatus.OK);

    }


}
