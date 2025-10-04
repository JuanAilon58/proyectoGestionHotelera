package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.UsuarioDTO;
import com.umg.proyecto.entity.Empleado;
import com.umg.proyecto.entity.Usuario;
import com.umg.proyecto.repository.EmpleadoRepository;
import com.umg.proyecto.repository.UsuarioRepository;
import com.umg.proyecto.service.UsuarioService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EmpleadoRepository empleadoRepository; // agregado

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                              EmpleadoRepository empleadoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    public List<UsuarioDTO> getAllUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO getUsuarioById(Integer id) {
        return usuarioRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
    }

    @Override
    public UsuarioDTO createUsuario(UsuarioDTO usuarioDTO) {
        Usuario usuario = new Usuario();
        usuario.setUsername(usuarioDTO.getUsername());
        usuario.setPassword(usuarioDTO.getPassword()); // mapeo de password
        usuario.setRol(usuarioDTO.getRol());

        Empleado empleado = empleadoRepository.findById(usuarioDTO.getIdEmpleado())
                .orElseThrow(() -> new EntityNotFoundException("Empleado no encontrado"));
        usuario.setEmpleado(empleado);

        Usuario saved = usuarioRepository.save(usuario);
        return mapToDTO(saved);
    }

    @Override
    public UsuarioDTO updateUsuario(Integer id, UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        usuario.setUsername(usuarioDTO.getUsername());
        usuario.setPassword(usuarioDTO.getPassword()); // mapeo de password
        usuario.setRol(usuarioDTO.getRol());

        Empleado empleado = empleadoRepository.findById(usuarioDTO.getIdEmpleado())
                .orElseThrow(() -> new EntityNotFoundException("Empleado no encontrado"));
        usuario.setEmpleado(empleado);

        Usuario updated = usuarioRepository.save(usuario);
        return mapToDTO(updated);
    }

    @Override
    public void deleteUsuario(Integer id) {
        usuarioRepository.deleteById(id);
    }

    private UsuarioDTO mapToDTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(usuario.getIdUsuario());
        dto.setUsername(usuario.getUsername());
        dto.setPassword(usuario.getPassword()); // mapeo password
        dto.setRol(usuario.getRol());

        if (usuario.getEmpleado() != null) {
            dto.setIdEmpleado(usuario.getEmpleado().getIdEmpleado());
        }
        return dto;
    }
}
