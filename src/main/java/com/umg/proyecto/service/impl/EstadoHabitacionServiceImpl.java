package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.EstadoHabitacionDTO;
import com.umg.proyecto.entity.EstadoHabitacion;
import com.umg.proyecto.repository.EstadoHabitacionRepository;
import com.umg.proyecto.service.EstadoHabitacionService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EstadoHabitacionServiceImpl implements EstadoHabitacionService {

    private final EstadoHabitacionRepository estadoHabitacionRepository;

    public EstadoHabitacionServiceImpl(EstadoHabitacionRepository estadoHabitacionRepository) {
        this.estadoHabitacionRepository = estadoHabitacionRepository;
    }

    @Override
    public List<EstadoHabitacionDTO> getAll() {
        return estadoHabitacionRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EstadoHabitacionDTO getById(Integer id) {
        EstadoHabitacion estadoHabitacion = estadoHabitacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EstadoHabitacion no encontrado"));
        return mapToDTO(estadoHabitacion);
    }

    @Override
    public EstadoHabitacionDTO create(EstadoHabitacionDTO dto) {
        EstadoHabitacion entity = mapToEntity(dto);
        EstadoHabitacion saved = estadoHabitacionRepository.save(entity);
        return mapToDTO(saved);
    }

    @Override
    public EstadoHabitacionDTO update(Integer id, EstadoHabitacionDTO dto) {
        EstadoHabitacion estadoHabitacion = estadoHabitacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EstadoHabitacion no encontrado"));

        estadoHabitacion.setNombreEstado(dto.getNombreEstado());

        EstadoHabitacion updated = estadoHabitacionRepository.save(estadoHabitacion);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        estadoHabitacionRepository.deleteById(id);
    }

    private EstadoHabitacionDTO mapToDTO(EstadoHabitacion entity) {
        EstadoHabitacionDTO dto = new EstadoHabitacionDTO();
        dto.setIdEstadoHabitacion(entity.getIdEstadoHabitacion());
        dto.setNombreEstado(entity.getNombreEstado());
        return dto;
    }

    private EstadoHabitacion mapToEntity(EstadoHabitacionDTO dto) {
        EstadoHabitacion entity = new EstadoHabitacion();
        entity.setNombreEstado(dto.getNombreEstado());
        return entity;
    }
}
