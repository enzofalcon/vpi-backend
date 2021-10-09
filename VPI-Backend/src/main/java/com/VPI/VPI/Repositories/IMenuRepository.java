package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.MenuEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMenuRepository extends JpaRepository<MenuEntity, Integer> {

    Boolean existsByNombre(String  nombre);
}


