package com.umg.proyecto.controller;

import com.umg.proyecto.dto.EstadoHabitacionDTO;
import com.umg.proyecto.service.EstadoHabitacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estado-habitaciones")
public class EstadoHabitacionController {

    private final EstadoHabitacionService estadoHabitacionService;

    public EstadoHabitacionController(EstadoHabitacionService estadoHabitacionService) {
        this.estadoHabitacionService = estadoHabitacionService;
    }

    @GetMapping
    public List<EstadoHabitacionDTO> getAll() {
        return estadoHabitacionService.getAll();
    }

    @GetMapping("/{id}")
    public EstadoHabitacionDTO getById(@PathVariable Integer id) {
        return estadoHabitacionService.getById(id);
    }

    @PostMapping
    public EstadoHabitacionDTO create(@RequestBody EstadoHabitacionDTO estadoHabitacionDTO) {
        return estadoHabitacionService.create(estadoHabitacionDTO);
    }

    @PutMapping("/{id}")
    public EstadoHabitacionDTO update(@PathVariable Integer id, @RequestBody EstadoHabitacionDTO estadoHabitacionDTO) {
        return estadoHabitacionService.update(id, estadoHabitacionDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        estadoHabitacionService.delete(id);
    }
}

