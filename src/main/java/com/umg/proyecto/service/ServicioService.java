package com.umg.proyecto.service;

import com.umg.proyecto.dto.ServicioDTO;
import java.util.List;

public interface ServicioService {
    List<ServicioDTO> getAll();
    ServicioDTO getById(Integer id);
    ServicioDTO create(ServicioDTO dto);
    ServicioDTO update(Integer id, ServicioDTO dto);
    void delete(Integer id);
}
