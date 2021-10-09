package com.VPI.VPI.Services;


import com.VPI.VPI.Entities.ClienteEntity;
import com.VPI.VPI.Repositories.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

@Service

public class ClienteService implements IClienteService {
    @Autowired
    private IClienteRepository clienteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public List<ClienteEntity> getAllClientes() {
        return clienteRepository.findAll();
    }


    public ClienteEntity createCliente(ClienteEntity cliente ) {
        String pass = cliente.getPassWord();
        String passEncript = passwordEncoder.encode(pass);

        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setEmail(cliente.getEmail());
        clienteEntity.setPassWord(passEncript);
        clienteEntity.setRol(ClienteEntity.Rol.Cliente);

        Date currentSqlDate = new Date(System.currentTimeMillis());
        clienteEntity.setFecha(currentSqlDate);
        clienteEntity.setNombre(cliente.getNombre());
        clienteEntity.setApellido(cliente.getApellido());
        clienteEntity.setBloqueado(false);
        clienteEntity.setCelular(cliente.getCelular());
        clienteEntity.setFoto(cliente.getFoto());

        return clienteRepository.save(clienteEntity);
    }



    @Override
    public boolean existsByEmail(String email) {
        return clienteRepository.existsByEmail(email);
    }

    @Override
    public Optional<ClienteEntity> findByEmail(String email) {
        return clienteRepository.findByEmail(email);
    }




    
}