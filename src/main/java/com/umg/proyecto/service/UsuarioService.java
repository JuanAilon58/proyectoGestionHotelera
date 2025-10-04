package com.umg.proyecto.service;

import com.umg.proyecto.dto.UsuarioDTO;
import java.util.List;

public interface UsuarioService {
    List<UsuarioDTO> getAllUsuarios();
    UsuarioDTO getUsuarioById(Integer id);
    UsuarioDTO createUsuario(UsuarioDTO usuarioDTO);
    UsuarioDTO updateUsuario(Integer id, UsuarioDTO usuarioDTO);
    void deleteUsuario(Integer id);
}
