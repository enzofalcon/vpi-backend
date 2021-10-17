package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.*;
import com.VPI.VPI.Services.*;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping(value = "/admin")
public class AdministradorController {

    @Autowired
    IAdminService adminService;

    @Autowired
    IRestauranteService restauranteService;

    @Autowired
    IClienteService clienteService;

    @Autowired
    IUsuarioService usuarioService;

    @PostMapping("aprobarRestaurante/{id}")
    public void aprobarRestaurante(@PathVariable("id") String id){
        this.adminService.aprobarRestarurante(id);
    }

    @PostMapping("/rechazarRestaurante")
    public ResponseEntity<?> rechazarRestaurante (@Valid @RequestBody RechazoBloqueoDTO rechazoDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        restauranteService.deleteByEmail(rechazoDto.getEmail(),rechazoDto.getMotivoRechazo());
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("/bloquearRestaurante")
    public ResponseEntity<?> bloquearRestaurante (@Valid @RequestBody RechazoBloqueoDTO rechazoDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        adminService.bloquearRestaurante(rechazoDto.getEmail(),rechazoDto.getMotivoRechazo());
        return new ResponseEntity(HttpStatus.OK);
    }
    @PostMapping("/bloquearCliente")
    public ResponseEntity<?> bloquearCliente (@Valid @RequestBody RechazoBloqueoDTO rechazoDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        adminService.bloquearCliente(rechazoDto.getEmail(),rechazoDto.getMotivoRechazo());
        return new ResponseEntity(HttpStatus.OK);
    }
    @GetMapping("restaurantesPendientes")
    public List<RestauranteDto> listarRestaurantesPendientes() {return this.restauranteService.findByConfirmado(false); }

    @PostMapping("/registroAdmin")
    public ResponseEntity<?> registroAdmin (@RequestParam("adminDto") String adminDto){

        NuevoAdminDto admin = new NuevoAdminDto();
        try {
            admin = new ObjectMapper().readValue(adminDto, NuevoAdminDto.class);
        } catch (JsonMappingException e) {
            e.printStackTrace();
        } catch (JsonGenerationException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        if(usuarioService.existsByEmail(admin.getEmail())){
            return new ResponseEntity(("El email ya se encuentra registrado"), HttpStatus.BAD_REQUEST);
        }

        adminService.createAdmin(admin);
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("restaurantesBusqueda")
    public List<UsuarioDto> restaurantesBusqueda(@RequestBody BusquedaUsuarioDto busquedaUsuarioDto) {

        if(busquedaUsuarioDto.getTipoCliente()) {
            return this.clienteService.buscarClientes(busquedaUsuarioDto.getBloqueado(),busquedaUsuarioDto.getTextoBusqueda());
        }
        else{
            return this.restauranteService.buscarRestaurantes(busquedaUsuarioDto.getBloqueado(),busquedaUsuarioDto.getTextoBusqueda());
        }

    }

}
