package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Conductor;
import com.cootramixtol.Enums.CategoriaLicencia;
import com.cootramixtol.Repository.ConductorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ConductorRepositoryImpl implements ConductorRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ConductorRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Conductor> mapper = new RowMapper<Conductor>() {
        @Override
        public Conductor mapRow(ResultSet rs, int rowNum) throws SQLException {
            Conductor c = new Conductor();
            c.setIdentificacion(rs.getString("identificacion"));
            c.setNombres(rs.getString("nombres"));
            c.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
            c.setActivo(rs.getBoolean("activo"));
            c.setNumeroLicencia(rs.getString("numero_licencia"));
            c.setCategoriaLicencia(CategoriaLicencia.valueOf(rs.getString("categoria_licencia")));
            c.setVigenciaLicencia(rs.getDate("vigencia_licencia").toLocalDate());
            c.setCelular(rs.getString("celular"));
            c.setCorreo(rs.getString("correo"));
            c.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            c.setUltimaActualizacion(rs.getTimestamp("ultima_actualizacion").toLocalDateTime());
            return c;
        }
    };

    @Override
    public void save(Conductor c) {
        String sql = """
            INSERT INTO conductores
            (identificacion, nombres, fecha_nacimiento, activo, numero_licencia,
            categoria_licencia, vigencia_licencia, celular, correo, fecha_registro, ultima_actualizacion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql,
                c.getIdentificacion(), c.getNombres(), c.getFechaNacimiento(), c.getActivo(),
                c.getNumeroLicencia(), c.getCategoriaLicencia().name(), c.getVigenciaLicencia(),
                c.getCelular(), c.getCorreo(), c.getFechaRegistro(), c.getUltimaActualizacion()
        );
    }

    @Override
    public Optional<Conductor> findByIdentificacion(String identificacion) {
        String sql = "SELECT * FROM conductores WHERE identificacion = ?";
        List<Conductor> lista = jdbcTemplate.query(sql, mapper, identificacion);
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Conductor> findAll() {
        return jdbcTemplate.query("SELECT * FROM conductores ORDER BY nombres", mapper);
    }

    @Override
    public List<Conductor> findByFiltros(String nombres, Boolean activo) {
        StringBuilder sql = new StringBuilder("SELECT * FROM conductores WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (nombres != null && !nombres.isBlank()) {
            sql.append(" AND nombres LIKE ?");
            params.add("%" + nombres + "%");
        }
        if (activo != null) {
            sql.append(" AND activo = ?");
            params.add(activo);
        }
        sql.append(" ORDER BY nombres");
        return jdbcTemplate.query(sql.toString(), mapper, params.toArray());
    }

    @Override
    public void update(Conductor c) {
        String sql = """
            UPDATE conductores SET nombres = ?, fecha_nacimiento = ?, activo = ?,
            numero_licencia = ?, categoria_licencia = ?, vigencia_licencia = ?,
            celular = ?, correo = ?, ultima_actualizacion = ?
            WHERE identificacion = ?
            """;
        jdbcTemplate.update(sql,
                c.getNombres(), c.getFechaNacimiento(), c.getActivo(),
                c.getNumeroLicencia(), c.getCategoriaLicencia().name(), c.getVigenciaLicencia(),
                c.getCelular(), c.getCorreo(), c.getUltimaActualizacion(), c.getIdentificacion()
        );
    }

    @Override
    public boolean existsByIdentificacion(String identificacion) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM conductores WHERE identificacion = ?",
                Integer.class, identificacion);
        return count != null && count > 0;
    }

    @Override
    public boolean existsByNumeroLicencia(String numeroLicencia, String identificacionExcluir) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM conductores WHERE numero_licencia = ? AND identificacion != ?",
                Integer.class, numeroLicencia, identificacionExcluir);
        return count != null && count > 0;
    }

    @Override
    public boolean tienVehiculoAsignado(String identificacion) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM vehiculos WHERE conductor_id = ? AND activo = 1",
                Integer.class, identificacion);
        return count != null && count > 0;
    }
}