package com.VPI.VPI.Services;

import com.VPI.VPI.Models.UsuarioModel;


import java.util.List;

public interface IUsuarioService {
    List<UsuarioModel> getAllUsuarios();
    UsuarioModel createUsuario( UsuarioModel usuario);
    UsuarioModel createUsuarioAFuego( );
}
