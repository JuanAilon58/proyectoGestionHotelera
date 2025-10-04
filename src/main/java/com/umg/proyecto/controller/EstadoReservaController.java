package com.umg.proyecto.controller;

import com.umg.proyecto.dto.EstadoReservaDTO;
import com.umg.proyecto.service.EstadoReservaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estado-reservas")
public class EstadoReservaController {

    private final EstadoReservaService estadoReservaService;

    public EstadoReservaController(EstadoReservaService estadoReservaService) {
        this.estadoReservaService = estadoReservaService;
    }

    @GetMapping
    public List<EstadoReservaDTO> getAll() {
        return estadoReservaService.getAll();
    }

    @GetMapping("/{id}")
    public EstadoReservaDTO getById(@PathVariable Integer id) {
        return estadoReservaService.getById(id);
    }

    @PostMapping
    public EstadoReservaDTO create(@RequestBody EstadoReservaDTO dto) {
        return estadoReservaService.create(dto);
    }

    @PutMapping("/{id}")
    public EstadoReservaDTO update(@PathVariable Integer id, @RequestBody EstadoReservaDTO dto) {
        return estadoReservaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        estadoReservaService.delete(id);
    }
}

