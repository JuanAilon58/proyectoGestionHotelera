package com.umg.proyecto.controller;

import com.umg.proyecto.dto.ConsumoDTO;
import com.umg.proyecto.service.ConsumoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consumos")
public class ConsumoController {

    private final ConsumoService consumoService;

    public ConsumoController(ConsumoService consumoService) {
        this.consumoService = consumoService;
    }

    @GetMapping
    public ResponseEntity<List<ConsumoDTO>> getAll() {
        return ResponseEntity.ok(consumoService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConsumoDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(consumoService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ConsumoDTO> create(@RequestBody ConsumoDTO dto) {
        return ResponseEntity.ok(consumoService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConsumoDTO> update(@PathVariable Integer id, @RequestBody ConsumoDTO dto) {
        return ResponseEntity.ok(consumoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        consumoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
