package com.umg.proyecto.service;

import com.umg.proyecto.dto.EstadoHabitacionDTO;
import java.util.List;

public interface EstadoHabitacionService {
    List<EstadoHabitacionDTO> getAll();
    EstadoHabitacionDTO getById(Integer id);
    EstadoHabitacionDTO create(EstadoHabitacionDTO dto);
    EstadoHabitacionDTO update(Integer id, EstadoHabitacionDTO dto);
    void delete(Integer id);
}
    