package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IAdminRepository extends JpaRepository<AdminEntity, String> {

   Optional<AdminEntity> findByEmail(String email);
   Boolean existsByEmail(String  email);
   Optional<AdminEntity> findByPasswordTemporal(String passwordTemporal);


}


