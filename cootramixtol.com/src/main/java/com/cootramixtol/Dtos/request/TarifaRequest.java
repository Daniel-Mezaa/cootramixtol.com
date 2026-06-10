package com.cootramixtol.Dtos.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class TarifaRequest {

    @NotNull(message = "Los aportes de gastos varios son obligatorios")
    @DecimalMin(value = "0.0", message = "El valor no puede ser negativo")
    private BigDecimal aportesGastosVarios;

    @NotNull(message = "El fondo de reposición es obligatorio")
    @DecimalMin(value = "0.0", message = "El valor no puede ser negativo")
    private BigDecimal fondoReposicion;

    @NotNull(message = "El aporte social por socio es obligatorio")
    @DecimalMin(value = "0.0", message = "El valor no puede ser negativo")
    private BigDecimal aporteSocialPorSocio;

    public TarifaRequest() {}

    public BigDecimal getAportesGastosVarios() { return aportesGastosVarios; }
    public void setAportesGastosVarios(BigDecimal aportesGastosVarios) { this.aportesGastosVarios = aportesGastosVarios; }

    public BigDecimal getFondoReposicion() { return fondoReposicion; }
    public void setFondoReposicion(BigDecimal fondoReposicion) { this.fondoReposicion = fondoReposicion; }

    public BigDecimal getAporteSocialPorSocio() { return aporteSocialPorSocio; }
    public void setAporteSocialPorSocio(BigDecimal aporteSocialPorSocio) { this.aporteSocialPorSocio = aporteSocialPorSocio; }
}