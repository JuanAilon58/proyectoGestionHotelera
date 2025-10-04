package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.CargoDTO;
import com.umg.proyecto.entity.Cargo;
import com.umg.proyecto.repository.CargoRepository;
import com.umg.proyecto.service.CargoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CargoServiceImpl implements CargoService {

    private final CargoRepository cargoRepository;

    public CargoServiceImpl(CargoRepository cargoRepository) {
        this.cargoRepository = cargoRepository;
    }

    @Override
    public List<CargoDTO> getAll() {
        return cargoRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public CargoDTO getById(Integer id) {
        return cargoRepository.findById(id).map(this::mapToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Cargo no encontrado"));
    }

    @Override
    public CargoDTO create(CargoDTO dto) {
        Cargo cargo = new Cargo();
        cargo.setNombreCargo(dto.getNombreCargo());
        return mapToDTO(cargoRepository.save(cargo));
    }

    @Override
    public CargoDTO update(Integer id, CargoDTO dto) {
        Cargo cargo = cargoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cargo no encontrado"));
        cargo.setNombreCargo(dto.getNombreCargo());
        return mapToDTO(cargoRepository.save(cargo));
    }

    @Override
    public void delete(Integer id) {
        cargoRepository.deleteById(id);
    }

    private CargoDTO mapToDTO(Cargo cargo) {
        CargoDTO dto = new CargoDTO();
        dto.setIdCargo(cargo.getIdCargo());
        dto.setNombreCargo(cargo.getNombreCargo());
        return dto;
    }
}
