package com.VPI.VPI.Services;


import com.VPI.VPI.Dtos.AltaAgregadoDto;
import com.VPI.VPI.Dtos.NuevoMenuDto;
import com.VPI.VPI.Dtos.NuevoRestauranteDto;
import com.VPI.VPI.Dtos.RestauranteDto;
import com.VPI.VPI.Entities.AgregadoEntity;
import com.VPI.VPI.Entities.ClienteEntity;
import com.VPI.VPI.Entities.MenuEntity;
import com.VPI.VPI.Entities.RestauranteEntity;
import com.VPI.VPI.Repositories.IAgregadoRepository;
import com.VPI.VPI.Repositories.IMenuRepository;
import com.VPI.VPI.Repositories.IRestauranteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service

public class RestauranteService implements IRestauranteService {
    @Autowired
    private IRestauranteRepository restauranteRepository;
    @Autowired
    private IMenuRepository menuRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private IAgregadoRepository agregadoRepository;

    @Autowired
    private  EmailService emialService;

    private MenuEntity mapToEntity(NuevoMenuDto menuDto)  {
        MenuEntity menuEntity = modelMapper.map(menuDto, MenuEntity.class);
        return menuEntity;
    }

    private RestauranteEntity mapToEntity(NuevoRestauranteDto restauranteDto)  {
        RestauranteEntity restauranteEntity = modelMapper.map(restauranteDto, RestauranteEntity.class);
        return restauranteEntity;
    }
    private AgregadoEntity mapToEntity(AltaAgregadoDto agregadoDto)  {
        AgregadoEntity agregadoEntity = modelMapper.map(agregadoDto, AgregadoEntity.class);
        return agregadoEntity;
    }

    private RestauranteDto mapToDto(RestauranteEntity restaurante)  {
        RestauranteDto res = modelMapper.map(restaurante, RestauranteDto.class);
        return res;
    }


    public List<RestauranteEntity> getAllClientes() {
        return restauranteRepository.findAll();
    }


    public RestauranteEntity createRestaurante(NuevoRestauranteDto restauranteDto ) {
        RestauranteEntity restaurante= mapToEntity(restauranteDto);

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
        restauranteEntity.setFoto(restauranteDto.getUrlFoto());
        restauranteEntity.setPrecioEnvio(restaurante.getPrecioEnvio());
        restauranteEntity.setHorario(restaurante.getHorario());

        return restauranteRepository.save(restauranteEntity);
    }

    public MenuEntity createMenu(NuevoMenuDto menuDto,String idRestaurante) {
        MenuEntity menu= mapToEntity(menuDto);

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
    public boolean existsMenu(String nombre, String idRestaurante) {

        Integer count = menuRepository.cantMenu(nombre,idRestaurante);
        if (count==0){
            return false;
        }else
            return  true;
    }

    @Override
    public Boolean existsByNombreRestaurante(String nombreRestaurante) {
        return restauranteRepository.existsByNombreRestaurante(nombreRestaurante);
    }

    @Override
    public Boolean existsByNroHabilitacion(String nroHabilitacion) {
        return restauranteRepository.existsByNroHabilitacion(nroHabilitacion);
    }

    @Override
    public boolean isBloqueado(String email) {
        Optional<RestauranteEntity> restOpt = restauranteRepository.findByEmail(email);
        RestauranteEntity restaurante = restOpt.get();
        return restaurante.getBloqueado();
    }

    @Override
    public boolean isConfirmado(String email) {
        Optional<RestauranteEntity> restOpt = restauranteRepository.findByEmail(email);
        RestauranteEntity restaurante = restOpt.get();
        return restaurante.getConfirmado();
    }

    @Override
    public AgregadoEntity altaAgregado(AltaAgregadoDto agregadoDto, String idRestaurante) {
        AgregadoEntity agregado= mapToEntity(agregadoDto);

        Optional<RestauranteEntity>  restauranteEntity = restauranteRepository.findByEmail(idRestaurante);
        RestauranteEntity restaurante = restauranteEntity.get();
        AgregadoEntity agregadoEntity = new AgregadoEntity();
        agregadoEntity.setRestaurante(restaurante);
        agregadoEntity.setCosto(agregadoDto.getCosto());
        agregadoEntity.setNombre(agregadoDto.getNombre());

        return agregadoRepository.save(agregadoEntity);
    }

    public List<RestauranteDto> findByConfirmado(Boolean confirmado){

        List<RestauranteEntity> restaurantes = restauranteRepository.findByConfirmado(false);

        List<RestauranteDto> restaurantesDto = new ArrayList<>();
        for (RestauranteEntity r: restaurantes) {
            RestauranteDto resta = mapToDto(r);

            restaurantesDto.add(resta);
        }

        return restaurantesDto;
    }

    public void deleteByEmail (String email, String motivo){


        restauranteRepository.deleteById(email);
        emialService.sendEmailRechazo(email,motivo);
    }

    public  Boolean abrirCerrar(String id, Boolean abierto){

        Optional<RestauranteEntity> restaurante = restauranteRepository.findByEmail(id);
        restaurante.get().setAbierto(abierto);
        restauranteRepository.save(restaurante.get());
        return abierto;
    }


}