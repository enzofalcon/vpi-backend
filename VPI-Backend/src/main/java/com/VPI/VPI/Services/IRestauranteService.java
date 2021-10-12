package com.VPI.VPI.Services;

import com.VPI.VPI.Dtos.NuevoMenuDto;
import com.VPI.VPI.Dtos.NuevoRestauranteDto;
import com.VPI.VPI.Dtos.RechazoRestauranteDTO;
import com.VPI.VPI.Entities.MenuEntity;
import com.VPI.VPI.Entities.RestauranteEntity;

import java.util.List;

public interface IRestauranteService {
    List<RestauranteEntity> getAllClientes();
    RestauranteEntity createRestaurante(NuevoRestauranteDto restauranteDto);
    MenuEntity createMenu(NuevoMenuDto menuDto, String idRestaurante);
    boolean existsMenu(String nombre,String idRestaurante);
    Boolean existsByNombreRestaurante(String  nombreRestaurante);
    Boolean existsByNroHabilitacion(String  nroHabilitacion);
    void aprobarRestaurante(RechazoRestauranteDTO rechazoDto);



}
