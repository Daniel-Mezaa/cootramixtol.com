package com.cootramixtol.Dtos.request;

import com.cootramixtol.Enums.TipoPlanilla;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public class PlanillaMasivaRequest {

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotEmpty(message = "Debe enviar al menos una placa")
    private List<String> placas;

    @NotNull(message = "El tipo de planilla es obligatorio")
    private TipoPlanilla tipoPlanilla;

    public PlanillaMasivaRequest() {}

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public List<String> getPlacas() { return placas; }
    public void setPlacas(List<String> placas) { this.placas = placas; }

    public TipoPlanilla getTipoPlanilla() { return tipoPlanilla; }
    public void setTipoPlanilla(TipoPlanilla tipoPlanilla) { this.tipoPlanilla = tipoPlanilla; }
}