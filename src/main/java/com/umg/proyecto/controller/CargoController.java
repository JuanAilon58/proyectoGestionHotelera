package com.umg.proyecto.controller;

import com.umg.proyecto.dto.CargoDTO;
import com.umg.proyecto.service.CargoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cargos")
public class CargoController {

    private final CargoService cargoService;

    public CargoController(CargoService cargoService) {
        this.cargoService = cargoService;
    }

    @GetMapping
    public List<CargoDTO> getAll() {
        return cargoService.getAll();
    }

    @GetMapping("/{id}")
    public CargoDTO getById(@PathVariable Integer id) {
        return cargoService.getById(id);
    }

    @PostMapping
    public CargoDTO create(@RequestBody CargoDTO dto) {
        return cargoService.create(dto);
    }

    @PutMapping("/{id}")
    public CargoDTO update(@PathVariable Integer id, @RequestBody CargoDTO dto) {
        return cargoService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        cargoService.delete(id);
    }
}
