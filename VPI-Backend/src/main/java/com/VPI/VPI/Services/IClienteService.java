package com.VPI.VPI.Services;

import com.VPI.VPI.Dtos.NuevoClienteDto;
import com.VPI.VPI.Entities.ClienteEntity;

public interface IClienteService {

    ClienteEntity createCliente(NuevoClienteDto clienteDto);
    boolean isBloqueado(String email);



}
