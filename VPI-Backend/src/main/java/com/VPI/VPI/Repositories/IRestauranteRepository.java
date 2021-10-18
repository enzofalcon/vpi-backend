package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.CalificacionEntity;
import com.VPI.VPI.Entities.RestauranteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.scheduling.support.SimpleTriggerContext;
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
   List<RestauranteEntity> findByBloqueadoTrueAndEmailIgnoreCaseContainingOrBloqueadoTrueAndNombreRestauranteIgnoreCaseContainingOrBloqueadoTrueAndCelularIgnoreCaseContaining(String busqueda,String busqueda2,String busqueda3);
   List<RestauranteEntity> findByBloqueadoFalseAndEmailIgnoreCaseContainingOrBloqueadoFalseAndNombreRestauranteIgnoreCaseContainingOrBloqueadoFalseAndCelularIgnoreCaseContaining(String busqueda,String busqueda2,String busqueda3);

   @Query("select c from CalificacionEntity c where c.isCliente=true and   c.restaurante_id = :restaurante")
   List<CalificacionEntity> obtenerMisCalificaciones(@Param("restaurante")String restaurante);





}


