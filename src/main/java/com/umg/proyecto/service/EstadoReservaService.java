package com.umg.proyecto.service;

import com.umg.proyecto.dto.EstadoReservaDTO;
import java.util.List;

public interface EstadoReservaService {
    
    List<EstadoReservaDTO> getAll();
    EstadoReservaDTO getById(Integer id);
    EstadoReservaDTO create(EstadoReservaDTO dto);
    EstadoReservaDTO update(Integer id, EstadoReservaDTO dto);
    void delete(Integer id);
}

