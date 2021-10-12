package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IPedidoRepository extends JpaRepository<PedidoEntity, Integer> {

   Optional<PedidoEntity> findByIdPedido(String email);




}


