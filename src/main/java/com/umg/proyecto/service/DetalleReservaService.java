package com.umg.proyecto.service;

import com.umg.proyecto.dto.DetalleReservaDTO;
import java.util.List;

public interface DetalleReservaService {
    List<DetalleReservaDTO> getAll();
    DetalleReservaDTO getById(Integer id);
    DetalleReservaDTO create(DetalleReservaDTO dto);
    DetalleReservaDTO update(Integer id, DetalleReservaDTO dto);
    void delete(Integer id);
}
