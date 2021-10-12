package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.RechazoRestauranteDTO;
import com.VPI.VPI.Services.IAdminService;
import com.VPI.VPI.Services.IRestauranteService;
import com.VPI.VPI.Services.RestauranteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/admin")
public class AdministradorController {

    @Autowired
    IAdminService adminService;

    @PostMapping("aprobarRestaurante/{id}")
    public void aprobarRestaurante(@PathVariable("id") String id){
        this.adminService.aprobarRestarurante(id);
    }


}
