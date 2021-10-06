package com.VPI.VPI.Services;

import com.VPI.VPI.Entities.AdminEntity;

import java.util.List;
import java.util.Optional;

public interface IAdminService {
    List<AdminEntity> getAllAdmins();
    AdminEntity createAdmin(AdminEntity admin);
    AdminEntity createAdminAFuego( );
    boolean existsByEmail(String email);
    Optional<AdminEntity> findByEmail(String email);


}
