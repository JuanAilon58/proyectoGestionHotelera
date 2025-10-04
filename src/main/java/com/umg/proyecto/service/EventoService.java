package com.umg.proyecto.service;

import com.umg.proyecto.dto.EventoDTO;
import java.util.List;

public interface EventoService {
    List<EventoDTO> getAll();
    EventoDTO getById(Integer id);
    EventoDTO create(EventoDTO dto);
    EventoDTO update(Integer id, EventoDTO dto);
    void delete(Integer id);
}
