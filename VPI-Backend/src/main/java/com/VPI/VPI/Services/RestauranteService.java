package com.VPI.VPI.Services;


import com.VPI.VPI.Entities.ClienteEntity;
import com.VPI.VPI.Entities.MenuEntity;
import com.VPI.VPI.Entities.RestauranteEntity;
import com.VPI.VPI.Repositories.IMenuRepository;
import com.VPI.VPI.Repositories.IRestauranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

@Service

public class RestauranteService implements IRestauranteService {
    @Autowired
    private IRestauranteRepository restauranteRepository;
    @Autowired
    private IMenuRepository menuRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public List<RestauranteEntity> getAllClientes() {
        return restauranteRepository.findAll();
    }


    public RestauranteEntity createRestaurante(RestauranteEntity restaurante ) {
        String pass = restaurante.getPassWord();
        String passEncript = passwordEncoder.encode(pass);

        RestauranteEntity restauranteEntity = new RestauranteEntity();
        restauranteEntity.setEmail(restaurante.getEmail());
        restauranteEntity.setPassWord(passEncript);
        restauranteEntity.setRol(ClienteEntity.Rol.Restaurante);
        Date currentSqlDate = new Date(System.currentTimeMillis());
        restauranteEntity.setFecha(currentSqlDate);

        restauranteEntity.setNombreRestaurante(restaurante.getNombreRestaurante());
        restauranteEntity.setNroHabilitacion(restaurante.getNroHabilitacion());
        restauranteEntity.setRazonSocial(restaurante.getRazonSocial());
        restauranteEntity.setRut(restaurante.getRut());
        restauranteEntity.setAbierto(false);
        restauranteEntity.setDireccion(restaurante.getDireccion());
        restauranteEntity.setDescripcionMenues(restaurante.getDescripcionMenues());
        restauranteEntity.setConfirmado(false);
        restauranteEntity.setBloqueado(false);
        restauranteEntity.setCelular(restaurante.getCelular());
        restauranteEntity.setFoto(restaurante.getFoto());
        restauranteEntity.setPrecioEnvio(restaurante.getPrecioEnvio());
        restauranteEntity.setHorario(restaurante.getHorario());

        return restauranteRepository.save(restauranteEntity);
    }

    public MenuEntity createMenu(MenuEntity menu,String idRestaurante) {
        //Optional<UsuarioEntity>  usuarioOpt = usuarioService.findByPassWordTemporal(changePassView.getPasswordTemporal());
        Optional<RestauranteEntity>  restauranteEntity = restauranteRepository.findByEmail(idRestaurante);
        RestauranteEntity restaurante = restauranteEntity.get();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.setRestaurante(restaurante);
        menuEntity.setNombre(menu.getNombre());
        menuEntity.setCategoria(menu.getCategoria());
        menuEntity.setPromocion(menu.getPromocion());
        menuEntity.setDescripcion(menu.getDescripcion());
        menuEntity.setCosto(menu.getCosto());
        menuEntity.setDescuento(menu.getDescuento());
        menuEntity.setImagen(menu.getImagen());


        return menuRepository.save(menuEntity);
    }


    @Override
    public Optional<RestauranteEntity> findByEmail(String email) {
        return restauranteRepository.findByEmail(email);
    }


    @Override
    public boolean existsMenu(String nombre) {
        return menuRepository.existsByNombre(nombre);
    }


    
}