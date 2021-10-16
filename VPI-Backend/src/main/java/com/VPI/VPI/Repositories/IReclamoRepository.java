package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.ReclamoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IReclamoRepository extends JpaRepository<ReclamoEntity, Integer> {

    Optional<ReclamoEntity> findByIdReclamo(Integer id);


}


