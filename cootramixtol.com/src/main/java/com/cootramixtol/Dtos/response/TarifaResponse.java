package com.cootramixtol.Dtos.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TarifaResponse {

    private Long id;
    private BigDecimal aportesGastosVarios;
    private BigDecimal fondoReposicion;
    private BigDecimal aporteSocialPorSocio;
    private BigDecimal total;
    private Boolean activo;
    private LocalDateTime fechaRegistro;
    private LocalDateTime ultimaActualizacion;

    public TarifaResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getAportesGastosVarios() { return aportesGastosVarios; }
    public void setAportesGastosVarios(BigDecimal aportesGastosVarios) { this.aportesGastosVarios = aportesGastosVarios; }

    public BigDecimal getFondoReposicion() { return fondoReposicion; }
    public void setFondoReposicion(BigDecimal fondoReposicion) { this.fondoReposicion = fondoReposicion; }

    public BigDecimal getAporteSocialPorSocio() { return aporteSocialPorSocio; }
    public void setAporteSocialPorSocio(BigDecimal aporteSocialPorSocio) { this.aporteSocialPorSocio = aporteSocialPorSocio; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
}