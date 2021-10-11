package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.*;
import com.VPI.VPI.Entities.UsuarioEntity;
import com.VPI.VPI.Security.Jwt.JwtUtil;
import com.VPI.VPI.Security.MyUserDetails;
import com.VPI.VPI.Security.UserDetailsServiceImpl;
import com.VPI.VPI.Services.ClienteService;
import com.VPI.VPI.Services.EmailService;
import com.VPI.VPI.Services.RestauranteService;
import com.VPI.VPI.Services.UsuarioService;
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
    ClienteService clienteService;
    @Autowired
    RestauranteService restauranteService;
    @Autowired
    private EmailService emailService;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    private ModelMapper modelMapper;
    @Value("${spring.mail.username}")
    private String mailFrom;



    @PreAuthorize("authenticated")
    @GetMapping("/GetLogeado")
    public Principal user(Principal user) {
        return user;
    }

    @PostMapping("/RegistroRestaurante")
    public ResponseEntity<?> registroRestaurante (@Valid @RequestBody NuevoRestauranteDto restauranteDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        if(usuarioService.existsByEmail(restauranteDto.getEmail())){
            return new ResponseEntity(("El email ya se encuentra registrado"),HttpStatus.BAD_REQUEST);
        }
        if(restauranteService.existsByNombreRestaurante(restauranteDto.getNombreRestaurante())){
            return new ResponseEntity(("El nombre ya se encuentra registrado"),HttpStatus.BAD_REQUEST);
        }
        if(restauranteService.existsByNroHabilitacion(restauranteDto.getNroHabilitacion())){
            return new ResponseEntity(("El numero de habilitación ya se encuentra registrado"),HttpStatus.BAD_REQUEST);
        }

        restauranteService.createRestaurante(restauranteDto);
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("/RegistroCliente")
    public ResponseEntity<?> registroCliente (@Valid @RequestBody NuevoClienteDto clienteDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        if(usuarioService.existsByEmail(clienteDto.getEmail())){
            return new ResponseEntity(("El email ya se encuentra registrado"),HttpStatus.BAD_REQUEST);
        }

        clienteService.createCliente(clienteDto);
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

    @PostMapping("/emailChangePassword")
    public ResponseEntity<?> sendEmailTemplate(@RequestBody EmailView emailView){
        Optional<UsuarioEntity> usuarioOpt = usuarioService.findByEmail(emailView.getMailTo());
        if(!usuarioOpt.isPresent())
            return new ResponseEntity("No existe ningun usuario con el correo ingresado", HttpStatus.BAD_REQUEST);

        UsuarioEntity usuario = usuarioOpt.get();
        emailView.setMailFrom(mailFrom);
        emailView.setMailTo(usuario.getEmail());
        emailView.setSubject("Cambio de contraseña");
        //emailView.setUserName(usuario.getNombre());
        UUID uuid = UUID.randomUUID();
        String passwordTemporal = uuid.toString();
        emailView.setPasswordTemporal(passwordTemporal);
        usuario.setPasswordTemporal(passwordTemporal);
        usuarioService.createUsuario(usuario);
        emailService.sendEmailTemplate(emailView);
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("/changePassword")
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePassView changePassView, BindingResult bindingResult){
        if (bindingResult.hasErrors())
            return new ResponseEntity("Campos mal ingresados", HttpStatus.BAD_REQUEST);
        if(!changePassView.getPassword().equals(changePassView.getConfirmPass()))
            return new ResponseEntity("Las contraseñas no coinciden", HttpStatus.BAD_REQUEST);
        Optional<UsuarioEntity>  usuarioOpt = usuarioService.findByPassWordTemporal(changePassView.getPasswordTemporal());
        if(!usuarioOpt.isPresent())
            return new ResponseEntity("No existe ningun usuario con estas credenciales", HttpStatus.NOT_FOUND);

        UsuarioEntity usuario = usuarioOpt.get();

        usuario.setPassWord(changePassView.getPassword());
        usuario.setPasswordTemporal(null);
        usuarioService.createUsuario(usuario);

        return new ResponseEntity(HttpStatus.OK);

    }

    @PostMapping("/altaMenu")
    public ResponseEntity<?> altaMenu (@RequestBody NuevoMenuDto menuDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        if(restauranteService.existsMenu(menuDto.getNombre(),menuDto.getRestaurante())){
            return new ResponseEntity(("El menu ya se encuentra registrado"),HttpStatus.BAD_REQUEST);
        }
        String idRestaurante = menuDto.getRestaurante();
        restauranteService.createMenu(menuDto, idRestaurante);
        return new ResponseEntity(HttpStatus.OK);
    }


}
