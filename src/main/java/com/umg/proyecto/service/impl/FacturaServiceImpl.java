package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.FacturaDTO;
import com.umg.proyecto.entity.Factura;
import com.umg.proyecto.entity.Reserva;
import com.umg.proyecto.entity.Usuario;
import com.umg.proyecto.repository.FacturaRepository;
import com.umg.proyecto.repository.ReservaRepository;
import com.umg.proyecto.repository.UsuarioRepository;
import com.umg.proyecto.service.FacturaService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;

    public FacturaServiceImpl(FacturaRepository facturaRepository, ReservaRepository reservaRepository, UsuarioRepository usuarioRepository) {
        this.facturaRepository = facturaRepository;
        this.reservaRepository = reservaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<FacturaDTO> getAll() {
        return facturaRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FacturaDTO getById(Integer id) {
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Factura no encontrada con id: " + id));
        return mapToDTO(factura);
    }

    @Override
    public FacturaDTO create(FacturaDTO dto) {
        Factura factura = mapToEntity(dto);
        Factura saved = facturaRepository.save(factura);
        return mapToDTO(saved);
    }

    @Override
    public FacturaDTO update(Integer id, FacturaDTO dto) {
        Factura facturaExistente = facturaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Factura no encontrada con id: " + id));

       
        facturaExistente.setNumeroFactura(dto.getNumeroFactura());
        facturaExistente.setFechaEmision(dto.getFechaEmision());
        facturaExistente.setMontoTotal(dto.getMontoTotal());

       
        Reserva reserva = reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con id: " + dto.getIdReserva()));
        facturaExistente.setReserva(reserva);

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + dto.getIdUsuario()));
        facturaExistente.setUsuario(usuario);

        Factura updated = facturaRepository.save(facturaExistente);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        if (!facturaRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar, Factura no encontrada con id: " + id);
        }
        facturaRepository.deleteById(id);
    }

   

    private FacturaDTO mapToDTO(Factura entity) {
        FacturaDTO dto = new FacturaDTO();
        dto.setIdFactura(entity.getIdFactura());
        dto.setNumeroFactura(entity.getNumeroFactura());
        dto.setFechaEmision(entity.getFechaEmision());
        dto.setMontoTotal(entity.getMontoTotal());
        
    
        dto.setIdReserva(entity.getReserva().getIdReserva());
        dto.setIdUsuario(entity.getUsuario().getIdUsuario());
        
        return dto;
    }

    private Factura mapToEntity(FacturaDTO dto) {
        Factura entity = new Factura();
        entity.setNumeroFactura(dto.getNumeroFactura());
        entity.setFechaEmision(dto.getFechaEmision());
        entity.setMontoTotal(dto.getMontoTotal());

  
        Reserva reserva = reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con id: " + dto.getIdReserva()));
        entity.setReserva(reserva);

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + dto.getIdUsuario()));
        entity.setUsuario(usuario);
        
        return entity;
    }
}