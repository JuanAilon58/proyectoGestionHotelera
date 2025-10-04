package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.EventoDTO;
import com.umg.proyecto.entity.Cliente;
import com.umg.proyecto.entity.Evento;
import com.umg.proyecto.entity.Usuario;
import com.umg.proyecto.repository.ClienteRepository;
import com.umg.proyecto.repository.EventoRepository;
import com.umg.proyecto.repository.UsuarioRepository;
import com.umg.proyecto.service.EventoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventoServiceImpl implements EventoService {

    private final EventoRepository eventoRepository;
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;

  
    public EventoServiceImpl(EventoRepository eventoRepository, ClienteRepository clienteRepository, UsuarioRepository usuarioRepository) {
        this.eventoRepository = eventoRepository;
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<EventoDTO> getAll() {
        return eventoRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EventoDTO getById(Integer id) {
        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento no encontrado con id: " + id));
        return mapToDTO(evento);
    }

    @Override
    public EventoDTO create(EventoDTO dto) {
        Evento evento = mapToEntity(dto);
        Evento saved = eventoRepository.save(evento);
        return mapToDTO(saved);
    }

    @Override
    public EventoDTO update(Integer id, EventoDTO dto) {
    
        Evento eventoExistente = eventoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento no encontrado con id: " + id));

     
        eventoExistente.setTipoEvento(dto.getTipoEvento());
        eventoExistente.setFecha(dto.getFecha());
        eventoExistente.setHoraInicio(dto.getHoraInicio());
        eventoExistente.setHoraFin(dto.getHoraFin());
        eventoExistente.setCantidadPersonas(dto.getCantidadPersonas());

        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + dto.getIdCliente()));
        eventoExistente.setCliente(cliente);

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + dto.getIdUsuario()));
        eventoExistente.setUsuario(usuario);

        Evento updated = eventoRepository.save(eventoExistente);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        if (!eventoRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar, Evento no encontrado con id: " + id);
        }
        eventoRepository.deleteById(id);
    }

  
    private EventoDTO mapToDTO(Evento entity) {
        EventoDTO dto = new EventoDTO();
        dto.setIdEvento(entity.getIdEvento());
        dto.setTipoEvento(entity.getTipoEvento());
        dto.setFecha(entity.getFecha());
        dto.setHoraInicio(entity.getHoraInicio());
        dto.setHoraFin(entity.getHoraFin());
        dto.setCantidadPersonas(entity.getCantidadPersonas());
        
    
        dto.setIdCliente(entity.getCliente().getIdCliente());
        dto.setIdUsuario(entity.getUsuario().getIdUsuario());
        
        return dto;
    }

    private Evento mapToEntity(EventoDTO dto) {
        Evento entity = new Evento();
        
      
        entity.setTipoEvento(dto.getTipoEvento());
        entity.setFecha(dto.getFecha());
        entity.setHoraInicio(dto.getHoraInicio());
        entity.setHoraFin(dto.getHoraFin());
        entity.setCantidadPersonas(dto.getCantidadPersonas());

  
        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + dto.getIdCliente()));
        entity.setCliente(cliente);

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + dto.getIdUsuario()));
        entity.setUsuario(usuario);
        
        return entity;
    }
}