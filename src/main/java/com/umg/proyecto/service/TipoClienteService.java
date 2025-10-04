package com.umg.proyecto.service;

import com.umg.proyecto.dto.TipoClienteDTO;
import java.util.List;

public interface TipoClienteService {
    List<TipoClienteDTO> getAll();
    TipoClienteDTO getById(Integer id);
    TipoClienteDTO create(TipoClienteDTO dto);
    TipoClienteDTO update(Integer id, TipoClienteDTO dto);
    void delete(Integer id);
}
