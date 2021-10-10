package com.VPI.VPI.Repositories;

import com.VPI.VPI.Entities.MenuEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IMenuRepository extends JpaRepository<MenuEntity, Integer> {

   @Query("select count(*) FROM MenuEntity m JOIN RestauranteEntity r on m.restaurante=r.email where m.nombre = :nombre and r.email=:restaurante")
   Integer cantMenu(@Param("nombre")String nombre, @Param("restaurante")String restaurante);

}


