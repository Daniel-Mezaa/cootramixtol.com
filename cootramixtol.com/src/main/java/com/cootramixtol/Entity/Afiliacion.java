package com.cootramixtol.Entity;

import com.cootramixtol.Enums.EstadoAfiliacion;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Afiliacion {
    private Long id;
    private String asociadoId;
    private String vehiculoPlaca;
    private LocalDate fechaAfiliacion;
    private LocalDate fechaFinAfiliacion;
    private EstadoAfiliacion estado;
    private LocalDateTime fechaRegistro;
    private LocalDateTime ultimaActualizacion;

    public Afiliacion() {}

    public Afiliacion(Long id, String asociadoId, String vehiculoPlaca,
                      LocalDate fechaAfiliacion, LocalDate fechaFinAfiliacion,
                      EstadoAfiliacion estado, LocalDateTime fechaRegistro,
                      LocalDateTime ultimaActualizacion) {
        this.id = id;
        this.asociadoId = asociadoId;
        this.vehiculoPlaca = vehiculoPlaca;
        this.fechaAfiliacion = fechaAfiliacion;
        this.fechaFinAfiliacion = fechaFinAfiliacion;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAsociadoId() { return asociadoId; }
    public void setAsociadoId(String asociadoId) { this.asociadoId = asociadoId; }

    public String getVehiculoPlaca() { return vehiculoPlaca; }
    public void setVehiculoPlaca(String vehiculoPlaca) { this.vehiculoPlaca = vehiculoPlaca; }

    public LocalDate getFechaAfiliacion() { return fechaAfiliacion; }
    public void setFechaAfiliacion(LocalDate fechaAfiliacion) { this.fechaAfiliacion = fechaAfiliacion; }

    public LocalDate getFechaFinAfiliacion() { return fechaFinAfiliacion; }
    public void setFechaFinAfiliacion(LocalDate fechaFinAfiliacion) { this.fechaFinAfiliacion = fechaFinAfiliacion; }

    public EstadoAfiliacion getEstado() { return estado; }
    public void setEstado(EstadoAfiliacion estado) { this.estado = estado; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
}
