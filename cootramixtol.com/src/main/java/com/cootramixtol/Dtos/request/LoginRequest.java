package com.cootramixtol.Dtos.request;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank(message = "La identificación es obligatoria")
    private String identificacion;

    @NotBlank(message = "La contraseña es obligatoria")
    private String contrasena;

    public LoginRequest() {}

    public LoginRequest(String identificacion, String contrasena) {
        this.identificacion = identificacion;
        this.contrasena = contrasena;
    }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}