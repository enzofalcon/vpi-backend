package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.RestauranteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IRestauranteRepository extends JpaRepository<RestauranteEntity, String> {

   Optional<RestauranteEntity> findByEmail(String email);
   Boolean existsByNombreRestaurante(String  nombreRestaurante);
   Boolean existsByNroHabilitacion(String  nroHabilitacion);
   List<RestauranteEntity> findByConfirmadoTrueAndAbiertoTrueAndBloqueadoFalse();
   List<RestauranteEntity> findByConfirmado(Boolean confirmado);
   void deleteById(String email);
   Optional<RestauranteEntity> findByNombreRestaurante(String nombreRestaurante);



}


