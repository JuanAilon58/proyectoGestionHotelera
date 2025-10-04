package com.umg.proyecto.controller;

import com.umg.proyecto.dto.ClienteDTO;
import com.umg.proyecto.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<ClienteDTO> getAll() {
        return clienteService.getAll();
    }

    @GetMapping("/{id}")
    public ClienteDTO getById(@PathVariable Integer id) {
        return clienteService.getById(id);
    }

    @PostMapping
    public ClienteDTO create(@RequestBody ClienteDTO dto) {
        return clienteService.create(dto);
    }

    @PutMapping("/{id}")
    public ClienteDTO update(@PathVariable Integer id, @RequestBody ClienteDTO dto) {
        return clienteService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        clienteService.delete(id);
    }
}
