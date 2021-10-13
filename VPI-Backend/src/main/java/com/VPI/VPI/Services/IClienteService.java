package com.VPI.VPI.Services;

import com.VPI.VPI.Dtos.AltaPedidoDto;
import com.VPI.VPI.Dtos.MenuDto;
import com.VPI.VPI.Dtos.NuevoClienteDto;
import com.VPI.VPI.Dtos.RestauranteDto;
import com.VPI.VPI.Entities.ClienteEntity;
import com.VPI.VPI.Entities.PedidoEntity;

import java.util.List;

public interface IClienteService {

    ClienteEntity createCliente(NuevoClienteDto clienteDto);
    boolean isBloqueado(String email);
    PedidoEntity altaPedido(AltaPedidoDto altaPedidoDto, String idRest, String idCliente);
    List<RestauranteDto> getRestaurantes();
    List<MenuDto> getMenusResturante(String nomRestaurante);




}
