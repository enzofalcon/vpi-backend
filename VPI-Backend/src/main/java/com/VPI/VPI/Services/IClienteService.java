package com.VPI.VPI.Services;

import com.VPI.VPI.Dtos.NuevoClienteDto;
import com.VPI.VPI.Entities.ClienteEntity;

import java.util.Optional;

public interface IClienteService {
    ClienteEntity createCliente(NuevoClienteDto clienteDto);
    Optional<ClienteEntity> findByEmail(String email);


}
