package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.HabitacionDTO;
import com.umg.proyecto.entity.EstadoHabitacion;
import com.umg.proyecto.entity.Habitacion;
import com.umg.proyecto.repository.EstadoHabitacionRepository;
import com.umg.proyecto.repository.HabitacionRepository;
import com.umg.proyecto.service.HabitacionService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HabitacionServiceImpl implements HabitacionService {

    private final HabitacionRepository habitacionRepository;
    private final EstadoHabitacionRepository estadoHabitacionRepository; 

    public HabitacionServiceImpl(HabitacionRepository habitacionRepository, EstadoHabitacionRepository estadoHabitacionRepository) {
        this.habitacionRepository = habitacionRepository;
        this.estadoHabitacionRepository = estadoHabitacionRepository; 
    }

    @Override
    public List<HabitacionDTO> getAll() {
        return habitacionRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public HabitacionDTO getById(Integer id) {
        Habitacion habitacion = habitacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Habitacion no encontrada con id: " + id));
        return mapToDTO(habitacion);
    }

    @Override
    public HabitacionDTO create(HabitacionDTO dto) {
        Habitacion habitacion = mapToEntity(dto);
        Habitacion saved = habitacionRepository.save(habitacion);
        return mapToDTO(saved);
    }

    @Override
    public HabitacionDTO update(Integer id, HabitacionDTO dto) {
        Habitacion habitacionExistente = habitacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Habitacion no encontrada con id: " + id));

     
        habitacionExistente.setNumero(dto.getNumero());
        habitacionExistente.setTipo(dto.getTipo());
        habitacionExistente.setPrecio(dto.getPrecio());

    
        EstadoHabitacion estado = estadoHabitacionRepository.findById(dto.getIdEstadoHabitacion())
                .orElseThrow(() -> new EntityNotFoundException("Estado de Habitación no encontrado con id: " + dto.getIdEstadoHabitacion()));
        habitacionExistente.setEstadoHabitacion(estado);

        Habitacion updated = habitacionRepository.save(habitacionExistente);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        if (!habitacionRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar, Habitación no encontrada con id: " + id);
        }
        habitacionRepository.deleteById(id);
    }

   

    private HabitacionDTO mapToDTO(Habitacion entity) {
        HabitacionDTO dto = new HabitacionDTO();
        dto.setIdHabitacion(entity.getIdHabitacion());
        dto.setNumero(entity.getNumero());
        dto.setTipo(entity.getTipo());
        dto.setPrecio(entity.getPrecio());
        
       
        dto.setIdEstadoHabitacion(entity.getEstadoHabitacion().getIdEstadoHabitacion());
        
        return dto;
    }

    private Habitacion mapToEntity(HabitacionDTO dto) {
        Habitacion entity = new Habitacion();
        entity.setNumero(dto.getNumero());
        entity.setTipo(dto.getTipo());
        entity.setPrecio(dto.getPrecio());

       
        EstadoHabitacion estado = estadoHabitacionRepository.findById(dto.getIdEstadoHabitacion())
                .orElseThrow(() -> new EntityNotFoundException("Estado de Habitación no encontrado con id: " + dto.getIdEstadoHabitacion()));
        entity.setEstadoHabitacion(estado);
        
        return entity;
    }
}