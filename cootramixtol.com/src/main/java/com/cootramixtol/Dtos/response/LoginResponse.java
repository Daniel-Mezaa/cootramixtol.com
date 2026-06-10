package com.cootramixtol.Dtos.response;

public class LoginResponse {

    private String token;
    private String tipo;
    private String identificacion;
    private String rol;
    private Long expiracionMs;

    public LoginResponse() {}

    public LoginResponse(String token, String identificacion, String rol, Long expiracionMs) {
        this.token = token;
        this.tipo = "Bearer";
        this.identificacion = identificacion;
        this.rol = rol;
        this.expiracionMs = expiracionMs;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public Long getExpiracionMs() { return expiracionMs; }
    public void setExpiracionMs(Long expiracionMs) { this.expiracionMs = expiracionMs; }
}