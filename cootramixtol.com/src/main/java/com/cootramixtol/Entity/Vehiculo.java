package com.cootramixtol.Entity;

import com.cootramixtol.Enums.TipoVehiculo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Vehiculo {
    private String placa;
    private String conductorId;
    private TipoVehiculo tipo;
    private String marca;
    private Integer modelo;
    private Integer capacidadPasajeros;
    private String color;
    private String tarjetaPropiedad;
    private Long tarifaId;
    private Boolean activo;
    private LocalDate vigenciaSoat;
    private LocalDate vigenciaRtm;
    private LocalDate fechaIngreso;
    private LocalDateTime fechaRegistro;
    private LocalDateTime ultimaActualizacion;

    public Vehiculo() {}

    public Vehiculo(String placa, String conductorId, TipoVehiculo tipo, String marca,
                    Integer modelo, Integer capacidadPasajeros, String color,
                    String tarjetaPropiedad, Long tarifaId, Boolean activo,
                    LocalDate vigenciaSoat, LocalDate vigenciaRtm, LocalDate fechaIngreso,
                    LocalDateTime fechaRegistro, LocalDateTime ultimaActualizacion) {
        this.placa = placa;
        this.conductorId = conductorId;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.capacidadPasajeros = capacidadPasajeros;
        this.color = color;
        this.tarjetaPropiedad = tarjetaPropiedad;
        this.tarifaId = tarifaId;
        this.activo = activo;
        this.vigenciaSoat = vigenciaSoat;
        this.vigenciaRtm = vigenciaRtm;
        this.fechaIngreso = fechaIngreso;
        this.fechaRegistro = fechaRegistro;
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getConductorId() { return conductorId; }
    public void setConductorId(String conductorId) { this.conductorId = conductorId; }

    public TipoVehiculo getTipo() { return tipo; }
    public void setTipo(TipoVehiculo tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public Integer getModelo() { return modelo; }
    public void setModelo(Integer modelo) { this.modelo = modelo; }

    public Integer getCapacidadPasajeros() { return capacidadPasajeros; }
    public void setCapacidadPasajeros(Integer capacidadPasajeros) { this.capacidadPasajeros = capacidadPasajeros; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getTarjetaPropiedad() { return tarjetaPropiedad; }
    public void setTarjetaPropiedad(String tarjetaPropiedad) { this.tarjetaPropiedad = tarjetaPropiedad; }

    public Long getTarifaId() { return tarifaId; }
    public void setTarifaId(Long tarifaId) { this.tarifaId = tarifaId; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public LocalDate getVigenciaSoat() { return vigenciaSoat; }
    public void setVigenciaSoat(LocalDate vigenciaSoat) { this.vigenciaSoat = vigenciaSoat; }

    public LocalDate getVigenciaRtm() { return vigenciaRtm; }
    public void setVigenciaRtm(LocalDate vigenciaRtm) { this.vigenciaRtm = vigenciaRtm; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
}
