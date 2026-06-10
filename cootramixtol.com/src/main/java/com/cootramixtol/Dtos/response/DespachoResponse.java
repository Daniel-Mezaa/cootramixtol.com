package com.cootramixtol.Dtos.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DespachoResponse {

    private Long id;
    private String ruta;
    private String vehiculoPlaca;
    private LocalTime hora;
    private LocalDate fecha;
    private Integer numeroPasajeros;
    private LocalDateTime fechaRegistro;

    public DespachoResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRuta() { return ruta; }
    public void setRuta(String ruta) { this.ruta = ruta; }

    public String getVehiculoPlaca() { return vehiculoPlaca; }
    public void setVehiculoPlaca(String vehiculoPlaca) { this.vehiculoPlaca = vehiculoPlaca; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Integer getNumeroPasajeros() { return numeroPasajeros; }
    public void setNumeroPasajeros(Integer numeroPasajeros) { this.numeroPasajeros = numeroPasajeros; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}