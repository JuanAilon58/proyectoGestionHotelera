package com.umg.proyecto.service;

import com.umg.proyecto.dto.ClienteDTO;
import java.util.List;

public interface ClienteService {
    List<ClienteDTO> getAll();
    ClienteDTO getById(Integer id);
    ClienteDTO create(ClienteDTO dto);
    ClienteDTO update(Integer id, ClienteDTO dto);
    void delete(Integer id);
}
