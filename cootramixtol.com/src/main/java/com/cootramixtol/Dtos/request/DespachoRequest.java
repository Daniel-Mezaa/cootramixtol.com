package com.cootramixtol.Dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public class DespachoRequest {

    @NotBlank(message = "La ruta es obligatoria")
    private String ruta;

    @NotBlank(message = "La placa del vehículo es obligatoria")
    private String vehiculoPlaca;

    @NotNull(message = "La hora es obligatoria")
    private LocalTime hora;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "El número de pasajeros es obligatorio")
    @Min(value = 0, message = "El número de pasajeros no puede ser negativo")
    private Integer numeroPasajeros;

    public DespachoRequest() {}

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
}
