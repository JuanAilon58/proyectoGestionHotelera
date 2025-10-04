package com.umg.proyecto.service;

import com.umg.proyecto.dto.HabitacionDTO;
import java.util.List;

public interface HabitacionService {
    List<HabitacionDTO> getAll();
    HabitacionDTO getById(Integer id);
    HabitacionDTO create(HabitacionDTO dto);
    HabitacionDTO update(Integer id, HabitacionDTO dto);
    void delete(Integer id);
}
