package com.umg.proyecto.service;

import com.umg.proyecto.dto.ConsumoDTO;
import java.util.List;

public interface ConsumoService {
    List<ConsumoDTO> getAll();
    ConsumoDTO getById(Integer id);
    ConsumoDTO create(ConsumoDTO dto);
    ConsumoDTO update(Integer id, ConsumoDTO dto);
    void delete(Integer id);
}
