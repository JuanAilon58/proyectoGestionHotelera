package com.umg.proyecto.service;

import com.umg.proyecto.dto.EmpleadoDTO;
import java.util.List;

public interface EmpleadoService {
    List<EmpleadoDTO> getAll();
    EmpleadoDTO getById(Integer id);
    EmpleadoDTO create(EmpleadoDTO dto);
    EmpleadoDTO update(Integer id, EmpleadoDTO dto);
    void delete(Integer id);
}
