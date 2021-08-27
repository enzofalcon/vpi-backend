package com.VPI.VPI.Repositories;

import com.VPI.VPI.Models.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUsuarioRepository extends JpaRepository<UsuarioModel, String> {

   Optional<UsuarioModel> findByEmail(String email);

}


