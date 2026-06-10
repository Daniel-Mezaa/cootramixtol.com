package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Asociado;
import com.cootramixtol.Repository.AsociadoRepository;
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
public class AsociadoRepositoryImpl implements AsociadoRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AsociadoRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Asociado> mapper = new RowMapper<Asociado>() {
        @Override
        public Asociado mapRow(ResultSet rs, int rowNum) throws SQLException {
            Asociado a = new Asociado();
            a.setIdentificacion(rs.getString("identificacion"));
            a.setNombres(rs.getString("nombres"));
            a.setCelular(rs.getString("celular"));
            a.setCorreo(rs.getString("correo"));
            a.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
            a.setFechaIngreso(rs.getDate("fecha_ingreso").toLocalDate());
            a.setActivo(rs.getBoolean("activo"));
            a.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            a.setUltimaActualizacion(rs.getTimestamp("ultima_actualizacion").toLocalDateTime());
            return a;
        }
    };

    @Override
    public void save(Asociado a) {
        String sql = """
            INSERT INTO asociados
            (identificacion, nombres, celular, correo, fecha_nacimiento, fecha_ingreso, activo, fecha_registro, ultima_actualizacion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql,
                a.getIdentificacion(), a.getNombres(), a.getCelular(), a.getCorreo(),
                a.getFechaNacimiento(), a.getFechaIngreso(), a.getActivo(),
                a.getFechaRegistro(), a.getUltimaActualizacion()
        );
    }

    @Override
    public Optional<Asociado> findByIdentificacion(String identificacion) {
        String sql = "SELECT * FROM asociados WHERE identificacion = ?";
        List<Asociado> lista = jdbcTemplate.query(sql, mapper, identificacion);
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Asociado> findAll() {
        return jdbcTemplate.query("SELECT * FROM asociados ORDER BY nombres", mapper);
    }

    @Override
    public List<Asociado> findByFiltros(String nombres, Boolean activo) {
        StringBuilder sql = new StringBuilder("SELECT * FROM asociados WHERE 1=1");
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
    public void update(Asociado a) {
        String sql = """
            UPDATE asociados SET nombres = ?, celular = ?, correo = ?,
            fecha_nacimiento = ?, fecha_ingreso = ?, activo = ?,
            ultima_actualizacion = ? WHERE identificacion = ?
            """;
        jdbcTemplate.update(sql,
                a.getNombres(), a.getCelular(), a.getCorreo(),
                a.getFechaNacimiento(), a.getFechaIngreso(), a.getActivo(),
                a.getUltimaActualizacion(), a.getIdentificacion()
        );
    }

    @Override
    public boolean existsByIdentificacion(String identificacion) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM asociados WHERE identificacion = ?", Integer.class, identificacion);
        return count != null && count > 0;
    }

    @Override
    public boolean existsByCelular(String celular, String identificacionExcluir) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM asociados WHERE celular = ? AND identificacion != ?",
                Integer.class, celular, identificacionExcluir);
        return count != null && count > 0;
    }

    @Override
    public boolean existsByCorreo(String correo, String identificacionExcluir) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM asociados WHERE correo = ? AND identificacion != ?",
                Integer.class, correo, identificacionExcluir);
        return count != null && count > 0;
    }
}