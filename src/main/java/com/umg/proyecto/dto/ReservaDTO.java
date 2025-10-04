package com.umg.proyecto.dto;

import java.time.LocalDate;
import java.util.List;

public class ReservaDTO {
    private Integer idReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private Integer idEstadoReserva;
    private Integer idCliente;
    private Integer idUsuario;
    private List<Integer> habitaciones; 
    
    public Integer getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Integer idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Integer getIdEstadoReserva() {
        return idEstadoReserva;
    }

    public void setIdEstadoReserva(Integer idEstadoReserva) {
        this.idEstadoReserva = idEstadoReserva;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public List<Integer> getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(List<Integer> habitaciones) {
        this.habitaciones = habitaciones;
    }
}