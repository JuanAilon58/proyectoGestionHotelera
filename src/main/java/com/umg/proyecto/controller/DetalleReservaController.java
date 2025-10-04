package com.umg.proyecto.controller;

import com.umg.proyecto.dto.DetalleReservaDTO;
import com.umg.proyecto.service.DetalleReservaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-reservas")
public class DetalleReservaController {

    private final DetalleReservaService detalleReservaService;

    public DetalleReservaController(DetalleReservaService detalleReservaService) {
        this.detalleReservaService = detalleReservaService;
    }

    @GetMapping
    public List<DetalleReservaDTO> getAll() {
        return detalleReservaService.getAll();
    }

    @GetMapping("/{id}")
    public DetalleReservaDTO getById(@PathVariable Integer id) {
        return detalleReservaService.getById(id);
    }

    @PostMapping
    public DetalleReservaDTO create(@RequestBody DetalleReservaDTO dto) {
        return detalleReservaService.create(dto);
    }

    @PutMapping("/{id}")
    public DetalleReservaDTO update(@PathVariable Integer id, @RequestBody DetalleReservaDTO dto) {
        return detalleReservaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        detalleReservaService.delete(id);
    }
}
