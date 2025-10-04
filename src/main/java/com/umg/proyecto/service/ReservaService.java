package com.umg.proyecto.service;

import com.umg.proyecto.dto.ReservaDTO;
import java.util.List;

public interface ReservaService {
    List<ReservaDTO> getAll();
    ReservaDTO getById(Integer id);
    ReservaDTO create(ReservaDTO dto);
    ReservaDTO update(Integer id, ReservaDTO dto);
    void delete(Integer id);
}
