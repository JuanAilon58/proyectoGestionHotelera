package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.ConsumoDTO;
import com.umg.proyecto.entity.Consumo;
import com.umg.proyecto.entity.Factura;
import com.umg.proyecto.entity.Reserva;
import com.umg.proyecto.entity.Servicio;
import com.umg.proyecto.repository.ConsumoRepository;
import com.umg.proyecto.repository.FacturaRepository;
import com.umg.proyecto.repository.ReservaRepository;
import com.umg.proyecto.repository.ServicioRepository;
import com.umg.proyecto.service.ConsumoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsumoServiceImpl implements ConsumoService {

    private final ConsumoRepository consumoRepository;
    private final ReservaRepository reservaRepository;
    private final ServicioRepository servicioRepository;
    private final FacturaRepository facturaRepository;

    public ConsumoServiceImpl(ConsumoRepository consumoRepository, ReservaRepository reservaRepository, ServicioRepository servicioRepository, FacturaRepository facturaRepository) {
        this.consumoRepository = consumoRepository;
        this.reservaRepository = reservaRepository;
        this.servicioRepository = servicioRepository;
        this.facturaRepository = facturaRepository;
    }

    @Override
    public List<ConsumoDTO> getAll() {
        return consumoRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ConsumoDTO getById(Integer id) {
        Consumo consumo = consumoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Consumo no encontrado"));
        return mapToDTO(consumo);
    }

    @Override
    public ConsumoDTO create(ConsumoDTO dto) {
        Consumo consumo = mapToEntity(dto);
        Consumo saved = consumoRepository.save(consumo);
        return mapToDTO(saved);
    }

    @Override
    public ConsumoDTO update(Integer id, ConsumoDTO dto) {
 
        Consumo consumoExistente = consumoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Consumo no encontrado para actualizar"));

        consumoExistente.setFecha(dto.getFecha());
        consumoExistente.setCantidad(dto.getCantidad());

        Reserva reserva = reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con id: " + dto.getIdReserva()));
        consumoExistente.setReserva(reserva);

        Servicio servicio = servicioRepository.findById(dto.getIdServicio())
                .orElseThrow(() -> new EntityNotFoundException("Servicio no encontrado con id: " + dto.getIdServicio()));
        consumoExistente.setServicio(servicio);

        if (dto.getIdFactura() != null) {
            Factura factura = facturaRepository.findById(dto.getIdFactura())
                    .orElseThrow(() -> new EntityNotFoundException("Factura no encontrada con id: " + dto.getIdFactura()));
            consumoExistente.setFactura(factura);
        } else {
            consumoExistente.setFactura(null);
        }

        Consumo updated = consumoRepository.save(consumoExistente);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        if (!consumoRepository.existsById(id)) {
            throw new EntityNotFoundException("Consumo no encontrado para eliminar");
        }
        consumoRepository.deleteById(id);
    }



    private ConsumoDTO mapToDTO(Consumo entity) {
        ConsumoDTO dto = new ConsumoDTO();
        dto.setIdConsumo(entity.getIdConsumo());
        dto.setFecha(entity.getFecha());
        dto.setCantidad(entity.getCantidad());
        dto.setIdReserva(entity.getReserva().getIdReserva());
        dto.setIdServicio(entity.getServicio().getIdServicio());
        if (entity.getFactura() != null) {
            dto.setIdFactura(entity.getFactura().getIdFactura());
        }
        return dto;
    }

    private Consumo mapToEntity(ConsumoDTO dto) {
        Consumo entity = new Consumo();
        entity.setFecha(dto.getFecha());
        entity.setCantidad(dto.getCantidad());

        Reserva reserva = reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con id: " + dto.getIdReserva()));
        entity.setReserva(reserva);

        Servicio servicio = servicioRepository.findById(dto.getIdServicio())
                .orElseThrow(() -> new EntityNotFoundException("Servicio no encontrado con id: " + dto.getIdServicio()));
        entity.setServicio(servicio);

        if (dto.getIdFactura() != null) {
            Factura factura = facturaRepository.findById(dto.getIdFactura())
                    .orElseThrow(() -> new EntityNotFoundException("Factura no encontrada con id: " + dto.getIdFactura()));
            entity.setFactura(factura);
        }
        
        return entity;
    }
}