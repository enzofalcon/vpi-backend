package com.VPI.VPI.Services;

import com.VPI.VPI.Entities.ClienteEntity;

import java.util.List;
import java.util.Optional;

public interface IClienteService {
    List<ClienteEntity> getAllClientes();
    ClienteEntity createCliente(ClienteEntity cliente);
    boolean existsByEmail(String email);
    Optional<ClienteEntity> findByEmail(String email);


}
