package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.CalificacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICalificacionRepository extends JpaRepository<CalificacionEntity, Integer> {


}
