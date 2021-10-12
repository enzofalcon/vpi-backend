package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.RechazoRestauranteDTO;
import com.VPI.VPI.Services.AdminService;
import com.VPI.VPI.Services.RestauranteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin()
@RestController
@RequestMapping(value = "/admin")
public class AdministradorController {

    @Autowired
    AdminService adminService;

    @PostMapping("/aprobarRestaurante/{id}")
    public void aprobarRestaurante(@PathVariable("id") String id){
        this.adminService.aprobarRestarurante(id);
    }


}
