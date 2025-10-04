package com.umg.proyecto.controller;

import com.umg.proyecto.dto.EmpleadoDTO;
import com.umg.proyecto.service.EmpleadoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public List<EmpleadoDTO> getAll() {
        return empleadoService.getAll();
    }

    @GetMapping("/{id}")
    public EmpleadoDTO getById(@PathVariable Integer id) {
        return empleadoService.getById(id);
    }

    @PostMapping
    public EmpleadoDTO create(@RequestBody EmpleadoDTO dto) {
        return empleadoService.create(dto);
    }

    @PutMapping("/{id}")
    public EmpleadoDTO update(@PathVariable Integer id, @RequestBody EmpleadoDTO dto) {
        return empleadoService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        empleadoService.delete(id);
    }
}
