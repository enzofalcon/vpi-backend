package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IClienteRepository extends JpaRepository<ClienteEntity, String> {

   Optional<ClienteEntity> findByEmail(String email);
   Boolean existsByEmail(String  email);
   Optional<ClienteEntity> findByPasswordTemporal(String passwordTemporal);


}


