package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.NuevoAdminDto;
import com.VPI.VPI.Dtos.NuevoClienteDto;
import com.VPI.VPI.Dtos.RechazoRestauranteDTO;
import com.VPI.VPI.Dtos.RestauranteDto;
import com.VPI.VPI.Services.*;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    IUsuarioService usuarioService;

    @PostMapping("aprobarRestaurante/{id}")
    public void aprobarRestaurante(@PathVariable("id") String id){
        this.adminService.aprobarRestarurante(id);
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

}
