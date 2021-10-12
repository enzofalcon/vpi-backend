package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.AltaPedidoDto;
import com.VPI.VPI.Services.IClienteService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

//@PreAuthorize("hasAuthority('Cliente')")//seguridad basica del controlador
@RestController
@RequestMapping(value = "/cliente")
@Api( tags = "Cliente")
public class ClienteController {
    @Autowired
    IClienteService clienteService;

    @PostMapping("/altaPedido")
    public ResponseEntity<?> altaPedido (@Valid @RequestBody AltaPedidoDto altaPedidoDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);
        String idCliente = altaPedidoDto.getCliente();
        String idRest = altaPedidoDto.getRestaurante();
        clienteService.altaPedido(altaPedidoDto,idRest,idCliente);
        return new ResponseEntity(HttpStatus.OK);
    }

}
