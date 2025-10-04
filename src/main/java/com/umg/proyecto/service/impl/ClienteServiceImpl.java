package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.ClienteDTO;
import com.umg.proyecto.entity.Cliente;
import com.umg.proyecto.entity.TipoCliente;
import com.umg.proyecto.repository.ClienteRepository;
import com.umg.proyecto.service.ClienteService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<ClienteDTO> getAll() {
        return clienteRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public ClienteDTO getById(Integer id) {
        return clienteRepository.findById(id).map(this::mapToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));
    }

    @Override
    public ClienteDTO create(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setApellido(dto.getApellido());
        cliente.setTelefono(dto.getTelefono());

        TipoCliente tipo = new TipoCliente();
        tipo.setIdTipoCliente(dto.getIdTipoCliente());
        cliente.setTipoCliente(tipo);

        return mapToDTO(clienteRepository.save(cliente));
    }

    @Override
    public ClienteDTO update(Integer id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));

        cliente.setNombre(dto.getNombre());
        cliente.setApellido(dto.getApellido());
        cliente.setTelefono(dto.getTelefono());

        TipoCliente tipo = new TipoCliente();
        tipo.setIdTipoCliente(dto.getIdTipoCliente());
        cliente.setTipoCliente(tipo);

        return mapToDTO(clienteRepository.save(cliente));
    }

    @Override
    public void delete(Integer id) {
        clienteRepository.deleteById(id);
    }

    private ClienteDTO mapToDTO(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setIdCliente(cliente.getIdCliente());
        dto.setNombre(cliente.getNombre());
        dto.setApellido(cliente.getApellido());
        dto.setTelefono(cliente.getTelefono());
        dto.setIdTipoCliente(cliente.getTipoCliente().getIdTipoCliente());
        return dto;
    }
}
