package com.umg.proyecto.service;

import com.umg.proyecto.dto.FacturaDTO;
import java.util.List;

public interface FacturaService {
    List<FacturaDTO> getAll();
    FacturaDTO getById(Integer id);
    FacturaDTO create(FacturaDTO dto);
    FacturaDTO update(Integer id, FacturaDTO dto);
    void delete(Integer id);
}
