package com.VPI.VPI.Services;

import com.VPI.VPI.Entities.MenuEntity;
import com.VPI.VPI.Entities.RestauranteEntity;

import java.util.List;
import java.util.Optional;

public interface IRestauranteService {
    List<RestauranteEntity> getAllClientes();
    RestauranteEntity createRestaurante(RestauranteEntity restaurante);
    Optional<RestauranteEntity> findByEmail(String email);
    MenuEntity createMenu(MenuEntity menu, String idRestaurante);
    boolean existsMenu(String nombre);


}
