package com.umg.proyecto.service.impl;

import com.umg.proyecto.dto.ReservaDTO;
import com.umg.proyecto.entity.*;
import com.umg.proyecto.repository.*;
import com.umg.proyecto.service.ReservaService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final EstadoReservaRepository estadoReservaRepository;
    private final HabitacionRepository habitacionRepository;
    private final DetalleReservaRepository detalleReservaRepository;

    public ReservaServiceImpl(ReservaRepository reservaRepository,
                              ClienteRepository clienteRepository,
                              UsuarioRepository usuarioRepository,
                              EstadoReservaRepository estadoReservaRepository,
                              HabitacionRepository habitacionRepository,
                              DetalleReservaRepository detalleReservaRepository) {
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
        this.estadoReservaRepository = estadoReservaRepository;
        this.habitacionRepository = habitacionRepository;
        this.detalleReservaRepository = detalleReservaRepository;
    }

    @Override
    public List<ReservaDTO> getAll() {
        return reservaRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ReservaDTO getById(Integer id) {
        return reservaRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada"));
    }

    @Override
    @Transactional
    public ReservaDTO create(ReservaDTO dto) {
        
        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));

       
        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

       
        EstadoReserva estado = estadoReservaRepository.findById(dto.getIdEstadoReserva())
                .orElseThrow(() -> new EntityNotFoundException("Estado de reserva no encontrado"));

        
        Reserva reserva = new Reserva();
        reserva.setFechaEntrada(dto.getFechaEntrada());
        reserva.setFechaSalida(dto.getFechaSalida());
        reserva.setCliente(cliente);
        reserva.setUsuario(usuario);
        reserva.setEstadoReserva(estado);

        reserva = reservaRepository.save(reserva);

        
        for (Integer idHabitacion : dto.getHabitaciones()) {
            Habitacion habitacion = habitacionRepository.findById(idHabitacion)
                    .orElseThrow(() -> new EntityNotFoundException("Habitación no encontrada"));

          
            if (habitacion.getEstadoHabitacion().getNombreEstado().equalsIgnoreCase("Ocupada")) {
                throw new IllegalStateException("La habitación " + habitacion.getNumero() + " ya está ocupada");
            }

           
            DetalleReserva detalle = new DetalleReserva();
            detalle.setReserva(reserva);
            detalle.setHabitacion(habitacion);
            detalleReservaRepository.save(detalle);

  
            habitacion.getEstadoHabitacion().setNombreEstado("Ocupada");
            habitacionRepository.save(habitacion);
        }

        return mapToDTO(reserva);
    }

    @Override
    @Transactional
    public ReservaDTO update(Integer id, ReservaDTO dto) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada"));

        reserva.setFechaEntrada(dto.getFechaEntrada());
        reserva.setFechaSalida(dto.getFechaSalida());

        
        EstadoReserva estado = estadoReservaRepository.findById(dto.getIdEstadoReserva())
                .orElseThrow(() -> new EntityNotFoundException("Estado de reserva no encontrado"));
        reserva.setEstadoReserva(estado);

        return mapToDTO(reservaRepository.save(reserva));
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada"));

        
        List<DetalleReserva> detalles = detalleReservaRepository.findAll()
                .stream()
                .filter(d -> d.getReserva().getIdReserva().equals(id))
                .toList();

        for (DetalleReserva detalle : detalles) {
            Habitacion habitacion = detalle.getHabitacion();
            habitacion.getEstadoHabitacion().setNombreEstado("Disponible");
            habitacionRepository.save(habitacion);
            detalleReservaRepository.delete(detalle);
        }

        reservaRepository.delete(reserva);
    }

    private ReservaDTO mapToDTO(Reserva reserva) {
        ReservaDTO dto = new ReservaDTO();
        dto.setIdReserva(reserva.getIdReserva());
        dto.setFechaEntrada(reserva.getFechaEntrada());
        dto.setFechaSalida(reserva.getFechaSalida());
        dto.setIdCliente(reserva.getCliente().getIdCliente());
        dto.setIdUsuario(reserva.getUsuario().getIdUsuario());
        dto.setIdEstadoReserva(reserva.getEstadoReserva().getIdEstadoReserva());

        
        List<Integer> habitaciones = detalleReservaRepository.findAll().stream()
                .filter(dr -> dr.getReserva().getIdReserva().equals(reserva.getIdReserva()))
                .map(dr -> dr.getHabitacion().getIdHabitacion())
                .toList();
        dto.setHabitaciones(habitaciones);

        return dto;
    }
}
