package com.umg.proyecto.controller;

import com.umg.proyecto.dto.TipoClienteDTO;
import com.umg.proyecto.service.TipoClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-cliente")
public class TipoClienteController {

    private final TipoClienteService tipoClienteService;

    public TipoClienteController(TipoClienteService tipoClienteService) {
        this.tipoClienteService = tipoClienteService;
    }

    @GetMapping
    public List<TipoClienteDTO> getAll() {
        return tipoClienteService.getAll();
    }

    @GetMapping("/{id}")
    public TipoClienteDTO getById(@PathVariable Integer id) {
        return tipoClienteService.getById(id);
    }

    @PostMapping
    public TipoClienteDTO create(@RequestBody TipoClienteDTO dto) {
        return tipoClienteService.create(dto);
    }

    @PutMapping("/{id}")
    public TipoClienteDTO update(@PathVariable Integer id, @RequestBody TipoClienteDTO dto) {
        return tipoClienteService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        tipoClienteService.delete(id);
    }
}
