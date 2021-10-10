package com.VPI.VPI.Services;


import com.VPI.VPI.Dtos.NuevoClienteDto;
import com.VPI.VPI.Entities.ClienteEntity;
import com.VPI.VPI.Repositories.IClienteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.Optional;

@Service

public class ClienteService implements IClienteService {
    @Autowired
    private IClienteRepository clienteRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private ClienteEntity mapToEntity(NuevoClienteDto clienteDto)  {
        ClienteEntity clienteEntity = modelMapper.map(clienteDto, ClienteEntity.class);
        return clienteEntity;
    }


    public ClienteEntity createCliente(NuevoClienteDto clienteDto ) {
        ClienteEntity cliente= mapToEntity(clienteDto);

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
    public Optional<ClienteEntity> findByEmail(String email) {
        return clienteRepository.findByEmail(email);
    }




    
}