package com.umg.proyecto.controller;

import com.umg.proyecto.dto.EventoDTO;
import com.umg.proyecto.service.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public ResponseEntity<List<EventoDTO>> getAll() {
        return ResponseEntity.ok(eventoService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(eventoService.getById(id));
    }

    @PostMapping
    public ResponseEntity<EventoDTO> create(@RequestBody EventoDTO dto) {
        EventoDTO eventoCreado = eventoService.create(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(eventoCreado.getIdEvento())
                .toUri();

        return ResponseEntity.created(location).body(eventoCreado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoDTO> update(@PathVariable Integer id, @RequestBody EventoDTO dto) {
        return ResponseEntity.ok(eventoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        eventoService.delete(id);
        return ResponseEntity.noContent().build(); 
    }
}