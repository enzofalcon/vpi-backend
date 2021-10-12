package com.VPI.VPI.Services;

import com.VPI.VPI.Dtos.AltaPedidoDto;
import com.VPI.VPI.Dtos.NuevoClienteDto;
import com.VPI.VPI.Entities.ClienteEntity;
import com.VPI.VPI.Entities.PedidoEntity;

public interface IClienteService {

    ClienteEntity createCliente(NuevoClienteDto clienteDto);
    boolean isBloqueado(String email);
    PedidoEntity altaPedido(AltaPedidoDto altaPedidoDto, String idRest, String idCliente);



}
