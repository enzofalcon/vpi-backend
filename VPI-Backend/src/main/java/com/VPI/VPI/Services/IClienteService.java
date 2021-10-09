package com.VPI.VPI.Services;

import com.VPI.VPI.Entities.ClienteEntity;

import java.util.List;
import java.util.Optional;

public interface IClienteService {
    List<ClienteEntity> getAllClientes();
    ClienteEntity createCliente(ClienteEntity cliente);
    Optional<ClienteEntity> findByEmail(String email);


}
