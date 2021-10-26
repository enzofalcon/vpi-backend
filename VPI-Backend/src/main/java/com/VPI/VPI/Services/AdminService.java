package com.VPI.VPI.Services;


import com.VPI.VPI.Dtos.NuevoAdminDto;
import com.VPI.VPI.Entities.*;
import com.VPI.VPI.Repositories.IAdminRepository;
import com.VPI.VPI.Repositories.IClienteRepository;
import com.VPI.VPI.Repositories.IPedidoRepository;
import com.VPI.VPI.Repositories.IRestauranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

@Service

public class AdminService implements IAdminService {
    @Autowired
    private IAdminRepository adminRepository;

    @Autowired
    private IRestauranteRepository restauranteRepository;

    @Autowired
    private IClienteRepository clienteRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private IPedidoRepository pedidoRepository;

    @Autowired
    private  EmailService emialService;

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private IRestauranteService restauranteService;

    public List<AdminEntity> getAllAdmins() {

        return adminRepository.findAll();
    }


    public AdminEntity createAdmin(NuevoAdminDto admin) {
        String pass = admin.getPassword();
        String passEncript = passwordEncoder.encode(pass);

        AdminEntity usuarioEntity = new AdminEntity();
        usuarioEntity.setEmail(admin.getEmail());
        usuarioEntity.setPassWord(passEncript);
        usuarioEntity.setRol(UsuarioEntity.Rol.Admin);
        Date currentSqlDate = new Date(System.currentTimeMillis());

        usuarioEntity.setFecha(currentSqlDate);

        return adminRepository.save(usuarioEntity);
    }

    public AdminEntity createAdminAFuego( ) {
        String pass = "1234";
        String passEncript = passwordEncoder.encode(pass);
        Date currentSqlDate = new Date(System.currentTimeMillis());

        AdminEntity adminEntity = new AdminEntity();
        adminEntity.setEmail("Admin");
        adminEntity.setPassWord(passEncript);
        adminEntity.setRol(UsuarioEntity.Rol.Admin);
        adminEntity.setPasswordTemporal(null);
        adminEntity.setFecha(currentSqlDate);

        return adminRepository.save(adminEntity);
    }

    public void aprobarRestarurante(String id)
    {
        Optional<RestauranteEntity> res = restauranteRepository.findByEmail(id);

        RestauranteEntity restaurante = res.get();

        restaurante.setConfirmado(true);

        restauranteRepository.save(restaurante);

        emialService.sendEmailAprobacion(id);

    }
    @Override
    public Optional<AdminEntity> findByEmail(String email) {
        return adminRepository.findByEmail(email);
    }

    public void bloquearRestaurante(String idRestaurante, String motivo){

        Optional<RestauranteEntity> restaurante = restauranteRepository.findByEmail(idRestaurante);
        restaurante.get().setBloqueado(true);
        List<PedidoEntity> pedidos = pedidoRepository.findByRestauranteOrderByIdPedidoDesc(restaurante.get());

        for(PedidoEntity p: pedidos){

            if(p.getEstado().toString().equals("Pendiente")) {
                p.setEstado(PedidoEntity.EstadoPedido.Rechazado);
                pedidoRepository.save(p);
            }
        }

        restauranteRepository.save(restaurante.get());
        emialService.sendEmailBloqueoRestaurante(idRestaurante,motivo);

    }
    public void bloquearCliente(String idCliente, String motivo){

        Optional<ClienteEntity> cliente = clienteRepository.findByEmail(idCliente);
        cliente.get().setBloqueado(true);

        clienteRepository.save(cliente.get());
        emialService.sendEmailBloqueoCliente(idCliente,motivo);

    }

    public void eliminarUsuario(Boolean isCliente, String idUsuario){

        if(isCliente){
            clienteService.eliminarMiCuenta(idUsuario);
        }else{
            restauranteService.eliminarCuenta(idUsuario);
        }
    }





    
}