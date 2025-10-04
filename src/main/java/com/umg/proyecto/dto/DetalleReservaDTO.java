package com.umg.proyecto.dto;

public class DetalleReservaDTO {
    private Integer idDetalleReserva;
    private Integer idReserva;
    private Integer idHabitacion;

    
    private String numeroHabitacion;   
    private String fechaReserva;      

    
    public Integer getIdDetalleReserva() {
        return idDetalleReserva;
    }

    public void setIdDetalleReserva(Integer idDetalleReserva) {
        this.idDetalleReserva = idDetalleReserva;
    }

    public Integer getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Integer idReserva) {
        this.idReserva = idReserva;
    }

    public Integer getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(Integer idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(String numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public String getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(String fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
}
