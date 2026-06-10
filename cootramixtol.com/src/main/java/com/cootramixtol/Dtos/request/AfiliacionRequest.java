package com.cootramixtol.Dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class AfiliacionRequest {

    @NotBlank(message = "El asociado es obligatorio")
    private String asociadoId;

    @NotBlank(message = "La placa del vehículo es obligatoria")
    private String vehiculoPlaca;

    @NotNull(message = "La fecha de afiliación es obligatoria")
    private LocalDate fechaAfiliacion;

    public AfiliacionRequest() {}

    public String getAsociadoId() { return asociadoId; }
    public void setAsociadoId(String asociadoId) { this.asociadoId = asociadoId; }

    public String getVehiculoPlaca() { return vehiculoPlaca; }
    public void setVehiculoPlaca(String vehiculoPlaca) { this.vehiculoPlaca = vehiculoPlaca; }

    public LocalDate getFechaAfiliacion() { return fechaAfiliacion; }
    public void setFechaAfiliacion(LocalDate fechaAfiliacion) { this.fechaAfiliacion = fechaAfiliacion; }
}