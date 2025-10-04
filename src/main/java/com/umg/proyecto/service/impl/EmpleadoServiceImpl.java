package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.EmpleadoDTO;
import com.umg.proyecto.entity.Cargo;
import com.umg.proyecto.entity.Empleado;
import com.umg.proyecto.repository.EmpleadoRepository;
import com.umg.proyecto.service.EmpleadoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoServiceImpl(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    public List<EmpleadoDTO> getAll() {
        return empleadoRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public EmpleadoDTO getById(Integer id) {
        return empleadoRepository.findById(id).map(this::mapToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Empleado no encontrado"));
    }

    @Override
    public EmpleadoDTO create(EmpleadoDTO dto) {
        Empleado empleado = new Empleado();
        empleado.setNombre(dto.getNombre());
        empleado.setApellido(dto.getApellido());
        empleado.setTelefono(dto.getTelefono());

        Cargo cargo = new Cargo();
        cargo.setIdCargo(dto.getIdCargo());
        empleado.setCargo(cargo);

        return mapToDTO(empleadoRepository.save(empleado));
    }

    @Override
    public EmpleadoDTO update(Integer id, EmpleadoDTO dto) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Empleado no encontrado"));

        empleado.setNombre(dto.getNombre());
        empleado.setApellido(dto.getApellido());
        empleado.setTelefono(dto.getTelefono());

        Cargo cargo = new Cargo();
        cargo.setIdCargo(dto.getIdCargo());
        empleado.setCargo(cargo);

        return mapToDTO(empleadoRepository.save(empleado));
    }

    @Override
    public void delete(Integer id) {
        empleadoRepository.deleteById(id);
    }

    private EmpleadoDTO mapToDTO(Empleado empleado) {
        EmpleadoDTO dto = new EmpleadoDTO();
        dto.setIdEmpleado(empleado.getIdEmpleado());
        dto.setNombre(empleado.getNombre());
        dto.setApellido(empleado.getApellido());
        dto.setTelefono(empleado.getTelefono());
        dto.setIdCargo(empleado.getCargo().getIdCargo());
        return dto;
    }
}
