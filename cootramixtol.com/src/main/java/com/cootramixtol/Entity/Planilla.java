package com.cootramixtol.Entity;

import com.cootramixtol.Enums.EstadoPlanilla;
import com.cootramixtol.Enums.TipoPlanilla;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Planilla {
    private Long numero;
    private LocalDate fecha;
    private LocalTime hora;
    private String conductorId;
    private String vehiculoPlaca;
    private Long tarifaId;
    private TipoPlanilla tipoPlanilla;
    private EstadoPlanilla estado;
    private String registradoPor;
    private LocalDateTime fechaRegistro;
    private LocalDateTime ultimaActualizacion;

    public Planilla() {}

    public Planilla(Long numero, LocalDate fecha, LocalTime hora, String conductorId,
                    String vehiculoPlaca, Long tarifaId, TipoPlanilla tipoPlanilla,
                    EstadoPlanilla estado, String registradoPor,
                    LocalDateTime fechaRegistro, LocalDateTime ultimaActualizacion) {
        this.numero = numero;
        this.fecha = fecha;
        this.hora = hora;
        this.conductorId = conductorId;
        this.vehiculoPlaca = vehiculoPlaca;
        this.tarifaId = tarifaId;
        this.tipoPlanilla = tipoPlanilla;
        this.estado = estado;
        this.registradoPor = registradoPor;
        this.fechaRegistro = fechaRegistro;
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public Long getNumero() { return numero; }
    public void setNumero(Long numero) { this.numero = numero; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public String getConductorId() { return conductorId; }
    public void setConductorId(String conductorId) { this.conductorId = conductorId; }

    public String getVehiculoPlaca() { return vehiculoPlaca; }
    public void setVehiculoPlaca(String vehiculoPlaca) { this.vehiculoPlaca = vehiculoPlaca; }

    public Long getTarifaId() { return tarifaId; }
    public void setTarifaId(Long tarifaId) { this.tarifaId = tarifaId; }

    public TipoPlanilla getTipoPlanilla() { return tipoPlanilla; }
    public void setTipoPlanilla(TipoPlanilla tipoPlanilla) { this.tipoPlanilla = tipoPlanilla; }

    public EstadoPlanilla getEstado() { return estado; }
    public void setEstado(EstadoPlanilla estado) { this.estado = estado; }

    public String getRegistradoPor() { return registradoPor; }
    public void setRegistradoPor(String registradoPor) { this.registradoPor = registradoPor; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
}
