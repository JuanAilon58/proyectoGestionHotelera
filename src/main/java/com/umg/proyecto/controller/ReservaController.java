package com.umg.proyecto.controller;

import com.umg.proyecto.dto.ReservaDTO;
import com.umg.proyecto.service.ReservaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<ReservaDTO> getAll() {
        return reservaService.getAll();
    }

    @GetMapping("/{id}")
    public ReservaDTO getById(@PathVariable Integer id) {
        return reservaService.getById(id);
    }

    @PostMapping
    public ReservaDTO create(@RequestBody ReservaDTO dto) {
        return reservaService.create(dto);
    }

    @PutMapping("/{id}")
    public ReservaDTO update(@PathVariable Integer id, @RequestBody ReservaDTO dto) {
        return reservaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        reservaService.delete(id);
    }
}
