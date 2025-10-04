package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.ServicioDTO;
import com.umg.proyecto.entity.Servicio;
import com.umg.proyecto.repository.ServicioRepository;
import com.umg.proyecto.service.ServicioService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioServiceImpl(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @Override
    public List<ServicioDTO> getAll() {
        return servicioRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ServicioDTO getById(Integer id) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Servicio no encontrado"));
        return mapToDTO(servicio);
    }

    @Override
    public ServicioDTO create(ServicioDTO dto) {
        Servicio servicio = mapToEntity(dto);
        Servicio saved = servicioRepository.save(servicio);
        return mapToDTO(saved);
    }

    @Override
    public ServicioDTO update(Integer id, ServicioDTO dto) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Servicio no encontrado"));

        servicio.setNombreServicio(dto.getNombreServicio());
        servicio.setTipoServicio(dto.getTipoServicio());
        servicio.setPrecio(dto.getPrecio());

        Servicio updated = servicioRepository.save(servicio);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        servicioRepository.deleteById(id);
    }

    
    private ServicioDTO mapToDTO(Servicio entity) {
        ServicioDTO dto = new ServicioDTO();
        dto.setIdServicio(entity.getIdServicio());
        dto.setNombreServicio(entity.getNombreServicio());
        dto.setTipoServicio(entity.getTipoServicio());
        dto.setPrecio(entity.getPrecio());
        return dto;
    }

    private Servicio mapToEntity(ServicioDTO dto) {
        Servicio entity = new Servicio();
        entity.setNombreServicio(dto.getNombreServicio());
        entity.setTipoServicio(dto.getTipoServicio());
        entity.setPrecio(dto.getPrecio());
        return entity;
    }
}
