package com.cootramixtol.Util;

import com.cootramixtol.Exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class ConsecutivoUtil {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ConsecutivoUtil(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public Long siguienteValor(String nombre) {

        String sqlSelect = "SELECT valor FROM consecutivos WHERE nombre = ? FOR UPDATE";
        Long valorActual = jdbcTemplate.queryForObject(sqlSelect, Long.class, nombre);

        if (valorActual == null) {
            throw new BusinessException(
                    "No se encontró el consecutivo: " + nombre,
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }

        Long nuevoValor = valorActual + 1;
        String sqlUpdate = "UPDATE consecutivos SET valor = ? WHERE nombre = ?";
        jdbcTemplate.update(sqlUpdate, nuevoValor, nombre);

        return nuevoValor;
    }

    public Long valorActual(String nombre) {
        String sql = "SELECT valor FROM consecutivos WHERE nombre = ?";
        return jdbcTemplate.queryForObject(sql, Long.class, nombre);
    }
}