package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.TipoClienteDTO;
import com.umg.proyecto.entity.TipoCliente;
import com.umg.proyecto.repository.TipoClienteRepository;
import com.umg.proyecto.service.TipoClienteService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TipoClienteServiceImpl implements TipoClienteService {

    private final TipoClienteRepository tipoClienteRepository;

    public TipoClienteServiceImpl(TipoClienteRepository tipoClienteRepository) {
        this.tipoClienteRepository = tipoClienteRepository;
    }

    @Override
    public List<TipoClienteDTO> getAll() {
        return tipoClienteRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public TipoClienteDTO getById(Integer id) {
        return tipoClienteRepository.findById(id).map(this::mapToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Tipo de cliente no encontrado"));
    }

    @Override
    public TipoClienteDTO create(TipoClienteDTO dto) {
        TipoCliente tipo = new TipoCliente();
        tipo.setNombreTipo(dto.getNombreTipo());
        return mapToDTO(tipoClienteRepository.save(tipo));
    }

    @Override
    public TipoClienteDTO update(Integer id, TipoClienteDTO dto) {
        TipoCliente tipo = tipoClienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tipo de cliente no encontrado"));
        tipo.setNombreTipo(dto.getNombreTipo());
        return mapToDTO(tipoClienteRepository.save(tipo));
    }

    @Override
    public void delete(Integer id) {
        tipoClienteRepository.deleteById(id);
    }

    private TipoClienteDTO mapToDTO(TipoCliente tipo) {
        TipoClienteDTO dto = new TipoClienteDTO();
        dto.setIdTipoCliente(tipo.getIdTipoCliente());
        dto.setNombreTipo(tipo.getNombreTipo());
        return dto;
    }
}
