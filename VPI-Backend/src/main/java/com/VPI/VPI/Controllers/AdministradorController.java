package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.RechazoRestauranteDTO;
import com.VPI.VPI.Services.RestauranteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/admin")
public class AdministradorController {

    @Autowired
    RestauranteService restauranteService;

    @PostMapping()
    public void aprobarRestaurante(@RequestBody RechazoRestauranteDTO rechazoDto){
        this.restauranteService.aprobarRestaurante(rechazoDto);
    }


}
