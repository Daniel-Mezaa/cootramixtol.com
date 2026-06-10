package com.cootramixtol.Dtos.response;

import com.cootramixtol.Enums.CategoriaLicencia;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ConductorResponse {

    private String identificacion;
    private String nombres;
    private LocalDate fechaNacimiento;
    private Boolean activo;
    private String numeroLicencia;
    private CategoriaLicencia categoriaLicencia;
    private LocalDate vigenciaLicencia;
    private String celular;
    private String correo;
    private LocalDateTime fechaRegistro;
    private LocalDateTime ultimaActualizacion;

    public ConductorResponse() {}

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public String getNumeroLicencia() { return numeroLicencia; }
    public void setNumeroLicencia(String numeroLicencia) { this.numeroLicencia = numeroLicencia; }

    public CategoriaLicencia getCategoriaLicencia() { return categoriaLicencia; }
    public void setCategoriaLicencia(CategoriaLicencia categoriaLicencia) { this.categoriaLicencia = categoriaLicencia; }

    public LocalDate getVigenciaLicencia() { return vigenciaLicencia; }
    public void setVigenciaLicencia(LocalDate vigenciaLicencia) { this.vigenciaLicencia = vigenciaLicencia; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
}