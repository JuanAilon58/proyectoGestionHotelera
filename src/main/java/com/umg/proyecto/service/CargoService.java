package com.umg.proyecto.service;

import com.umg.proyecto.dto.CargoDTO;
import java.util.List;

public interface CargoService {
    List<CargoDTO> getAll();
    CargoDTO getById(Integer id);
    CargoDTO create(CargoDTO dto);
    CargoDTO update(Integer id, CargoDTO dto);
    void delete(Integer id);
}
