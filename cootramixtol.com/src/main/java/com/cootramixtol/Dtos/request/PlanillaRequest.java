package com.cootramixtol.Dtos.request;

import com.cootramixtol.Enums.TipoPlanilla;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public class PlanillaRequest {

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "La placa del vehículo es obligatoria")
    private String vehiculoPlaca;

    @NotNull(message = "El tipo de planilla es obligatorio")
    private TipoPlanilla tipoPlanilla;

    public PlanillaRequest() {}

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getVehiculoPlaca() { return vehiculoPlaca; }
    public void setVehiculoPlaca(String vehiculoPlaca) { this.vehiculoPlaca = vehiculoPlaca; }

    public TipoPlanilla getTipoPlanilla() { return tipoPlanilla; }
    public void setTipoPlanilla(TipoPlanilla tipoPlanilla) { this.tipoPlanilla = tipoPlanilla; }
}