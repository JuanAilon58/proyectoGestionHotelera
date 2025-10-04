package com.umg.proyecto.controller;

import com.umg.proyecto.dto.HabitacionDTO;
import com.umg.proyecto.service.HabitacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
public class HabitacionController {

    private final HabitacionService habitacionService;

    public HabitacionController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    
    @GetMapping
    public ResponseEntity<List<HabitacionDTO>> getAll() {
        List<HabitacionDTO> habitaciones = habitacionService.getAll();
        return ResponseEntity.ok(habitaciones);
    }

  
    @GetMapping("/{id}")
    public ResponseEntity<HabitacionDTO> getById(@PathVariable Integer id) {
        HabitacionDTO habitacion = habitacionService.getById(id);
        if (habitacion == null) {
            return ResponseEntity.notFound().build(); 
        }
        return ResponseEntity.ok(habitacion);
    }

    
    @PostMapping
    public ResponseEntity<HabitacionDTO> create(@RequestBody HabitacionDTO dto) {
        HabitacionDTO nuevaHabitacion = habitacionService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaHabitacion); 
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<HabitacionDTO> update(@PathVariable Integer id, @RequestBody HabitacionDTO dto) {
        HabitacionDTO actualizada = habitacionService.update(id, dto);
        if (actualizada == null) {
            return ResponseEntity.notFound().build(); 
        }
        return ResponseEntity.ok(actualizada);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        HabitacionDTO habitacion = habitacionService.getById(id);
        if (habitacion == null) {
            return ResponseEntity.notFound().build(); 
        }
        habitacionService.delete(id);
        return ResponseEntity.noContent().build(); 
    }
}
