package com.VPI.VPI.Services;

import com.VPI.VPI.Dtos.*;
import com.VPI.VPI.Entities.AgregadoEntity;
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
    boolean isBloqueado(String email);
    boolean isConfirmado(String email);
    AgregadoEntity altaAgregado(AltaAgregadoDto agregadoDto, String idRestaurante);
    List<RestauranteDto> findByConfirmado(Boolean confirmado);
    void deleteByEmail(String email,String motivo);
<<<<<<< HEAD
    List<AltaPedidoDto> pedidoByRestaurante(String idRestaurante);
=======
    Boolean abrirCerrar (String idRestaurante, Boolean abierto);
>>>>>>> f6b62d09a665744917a4c50ed990bdf0f5a28346



}
