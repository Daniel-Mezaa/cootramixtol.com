package com.cootramixtol.Dtos.request;

import com.cootramixtol.Enums.TipoVehiculo;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class VehiculoRequest {

    @NotBlank(message = "La placa es obligatoria")
    private String placa;

    @NotBlank(message = "El conductor es obligatorio")
    private String conductorId;

    @NotNull(message = "El tipo de vehículo es obligatorio")
    private TipoVehiculo tipo;

    @NotBlank(message = "La marca es obligatoria")
    private String marca;

    @NotNull(message = "El modelo es obligatorio")
    private Integer modelo;

    @NotNull(message = "La capacidad de pasajeros es obligatoria")
    @Min(value = 1, message = "La capacidad debe ser mayor a 0")
    private Integer capacidadPasajeros;

    @NotBlank(message = "El color es obligatorio")
    private String color;

    @NotBlank(message = "La tarjeta de propiedad es obligatoria")
    private String tarjetaPropiedad;

    @NotNull(message = "La tarifa es obligatoria")
    private Long tarifaId;

    @NotNull(message = "La vigencia del SOAT es obligatoria")
    private LocalDate vigenciaSoat;

    @NotNull(message = "La vigencia de la RTM es obligatoria")
    private LocalDate vigenciaRtm;

    @NotNull(message = "La fecha de ingreso es obligatoria")
    private LocalDate fechaIngreso;

    public VehiculoRequest() {}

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

    public LocalDate getVigenciaSoat() { return vigenciaSoat; }
    public void setVigenciaSoat(LocalDate vigenciaSoat) { this.vigenciaSoat = vigenciaSoat; }

    public LocalDate getVigenciaRtm() { return vigenciaRtm; }
    public void setVigenciaRtm(LocalDate vigenciaRtm) { this.vigenciaRtm = vigenciaRtm; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }
}