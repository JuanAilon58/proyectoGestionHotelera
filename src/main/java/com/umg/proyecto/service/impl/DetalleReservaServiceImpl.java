package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.DetalleReservaDTO;
import com.umg.proyecto.entity.DetalleReserva;
import com.umg.proyecto.entity.Reserva;
import com.umg.proyecto.entity.Habitacion;
import com.umg.proyecto.repository.DetalleReservaRepository;
import com.umg.proyecto.repository.ReservaRepository;
import com.umg.proyecto.repository.HabitacionRepository;
import com.umg.proyecto.service.DetalleReservaService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DetalleReservaServiceImpl implements DetalleReservaService {

    private final DetalleReservaRepository detalleReservaRepository;
    private final ReservaRepository reservaRepository;
    private final HabitacionRepository habitacionRepository;

    public DetalleReservaServiceImpl(DetalleReservaRepository detalleReservaRepository,
                                     ReservaRepository reservaRepository,
                                     HabitacionRepository habitacionRepository) {
        this.detalleReservaRepository = detalleReservaRepository;
        this.reservaRepository = reservaRepository;
        this.habitacionRepository = habitacionRepository;
    }

    @Override
    public List<DetalleReservaDTO> getAll() {
        return detalleReservaRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DetalleReservaDTO getById(Integer id) {
        DetalleReserva detalle = detalleReservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DetalleReserva no encontrado"));
        return mapToDTO(detalle);
    }

    @Override
    public DetalleReservaDTO create(DetalleReservaDTO dto) {
        DetalleReserva detalle = mapToEntity(dto);
        DetalleReserva saved = detalleReservaRepository.save(detalle);
        return mapToDTO(saved);
    }

    @Override
    public DetalleReservaDTO update(Integer id, DetalleReservaDTO dto) {
        DetalleReserva detalle = detalleReservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DetalleReserva no encontrado"));

        Reserva reserva = reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada"));
        Habitacion habitacion = habitacionRepository.findById(dto.getIdHabitacion())
                .orElseThrow(() -> new EntityNotFoundException("Habitacion no encontrada"));

        detalle.setReserva(reserva);
        detalle.setHabitacion(habitacion);

        DetalleReserva updated = detalleReservaRepository.save(detalle);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        detalleReservaRepository.deleteById(id);
    }


    private DetalleReservaDTO mapToDTO(DetalleReserva detalle) {
        DetalleReservaDTO dto = new DetalleReservaDTO();
        dto.setIdDetalleReserva(detalle.getIdDetalleReserva());
        dto.setIdReserva(detalle.getReserva().getIdReserva());
        dto.setIdHabitacion(detalle.getHabitacion().getIdHabitacion());
        return dto;
    }

    private DetalleReserva mapToEntity(DetalleReservaDTO dto) {
        DetalleReserva detalle = new DetalleReserva();

        Reserva reserva = reservaRepository.findById(dto.getIdReserva())
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada"));
        Habitacion habitacion = habitacionRepository.findById(dto.getIdHabitacion())
                .orElseThrow(() -> new EntityNotFoundException("Habitacion no encontrada"));

        detalle.setReserva(reserva);
        detalle.setHabitacion(habitacion);

        return detalle;
    }
}
