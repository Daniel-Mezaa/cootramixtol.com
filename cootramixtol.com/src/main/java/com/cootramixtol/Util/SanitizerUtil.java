package com.cootramixtol.Util;

import org.springframework.stereotype.Component;

@Component
public class SanitizerUtil {


    public String sanitizar(String valor) {
        if (valor == null) return null;

        String limpio = valor.replaceAll("<[^>]*>", "");
        limpio = limpio.replaceAll("['\";\\\\]", "");
        limpio = limpio.replaceAll("[\\x00-\\x1F\\x7F]", "");
        return limpio.trim();
    }

    public String sanitizarPlaca(String placa) {
        if (placa == null) return null;
        return placa.replaceAll("[^a-zA-Z0-9]", "").toUpperCase().trim();
    }

    public String sanitizarIdentificacion(String id) {
        if (id == null) return null;
        return id.replaceAll("[^0-9]", "").trim();
    }

    public String sanitizarCorreo(String correo) {
        if (correo == null) return null;
        return correo.replaceAll("[<>\"'%;()&+]", "").toLowerCase().trim();
    }

    public String sanitizarTexto(String texto) {
        if (texto == null) return null;
        return texto.replaceAll("[<>\"'%;()&+\\\\]", "").trim();
    }
}