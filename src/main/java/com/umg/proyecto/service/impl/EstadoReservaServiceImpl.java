package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.EstadoReservaDTO;
import com.umg.proyecto.entity.EstadoReserva;
import com.umg.proyecto.repository.EstadoReservaRepository;
import com.umg.proyecto.service.EstadoReservaService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EstadoReservaServiceImpl implements EstadoReservaService {

    private final EstadoReservaRepository estadoReservaRepository;

    public EstadoReservaServiceImpl(EstadoReservaRepository estadoReservaRepository) {
        this.estadoReservaRepository = estadoReservaRepository;
    }

    @Override
    public List<EstadoReservaDTO> getAll() {
        return estadoReservaRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EstadoReservaDTO getById(Integer id) {
        EstadoReserva estadoReserva = estadoReservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EstadoReserva no encontrado"));
        return mapToDTO(estadoReserva);
    }

    @Override
    public EstadoReservaDTO create(EstadoReservaDTO dto) {
        EstadoReserva estadoReserva = mapToEntity(dto);
        EstadoReserva saved = estadoReservaRepository.save(estadoReserva);
        return mapToDTO(saved);
    }

    @Override
    public EstadoReservaDTO update(Integer id, EstadoReservaDTO dto) {
        EstadoReserva estadoReserva = estadoReservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EstadoReserva no encontrado"));

        estadoReserva.setNombreEstado(dto.getNombreEstado());

        EstadoReserva updated = estadoReservaRepository.save(estadoReserva);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        estadoReservaRepository.deleteById(id);
    }

    private EstadoReservaDTO mapToDTO(EstadoReserva estadoReserva) {
        EstadoReservaDTO dto = new EstadoReservaDTO();
        dto.setIdEstadoReserva(estadoReserva.getIdEstadoReserva());
        dto.setNombreEstado(estadoReserva.getNombreEstado());
        return dto;
    }

    private EstadoReserva mapToEntity(EstadoReservaDTO dto) {
        EstadoReserva estadoReserva = new EstadoReserva();
        estadoReserva.setNombreEstado(dto.getNombreEstado());
        return estadoReserva;
    }
}
