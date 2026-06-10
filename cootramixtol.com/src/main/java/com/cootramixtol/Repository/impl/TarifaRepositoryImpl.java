package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Tarifa;
import com.cootramixtol.Repository.TarifaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class TarifaRepositoryImpl implements TarifaRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public TarifaRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Tarifa> mapper = new RowMapper<Tarifa>() {
        @Override
        public Tarifa mapRow(ResultSet rs, int rowNum) throws SQLException {
            Tarifa t = new Tarifa();
            t.setId(rs.getLong("id"));
            t.setAportesGastosVarios(rs.getBigDecimal("aportes_gastos_varios"));
            t.setFondoReposicion(rs.getBigDecimal("fondo_reposicion"));
            t.setAporteSocialPorSocio(rs.getBigDecimal("aporte_social_por_socio"));
            t.setTotal(rs.getBigDecimal("total"));
            t.setActivo(rs.getBoolean("activo"));
            t.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            t.setUltimaActualizacion(rs.getTimestamp("ultima_actualizacion").toLocalDateTime());
            return t;
        }
    };

    @Override
    public void save(Tarifa t) {
        String sql = """
            INSERT INTO tarifas
            (id, aportes_gastos_varios, fondo_reposicion, aporte_social_por_socio,
            total, activo, fecha_registro, ultima_actualizacion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql,
                t.getId(), t.getAportesGastosVarios(), t.getFondoReposicion(),
                t.getAporteSocialPorSocio(), t.getTotal(), t.getActivo(),
                t.getFechaRegistro(), t.getUltimaActualizacion()
        );
    }

    @Override
    public Optional<Tarifa> findById(Long id) {
        String sql = "SELECT * FROM tarifas WHERE id = ?";
        List<Tarifa> lista = jdbcTemplate.query(sql, mapper, id);
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Tarifa> findAll() {
        return jdbcTemplate.query("SELECT * FROM tarifas ORDER BY id", mapper);
    }

    @Override
    public List<Tarifa> findByActivo(Boolean activo) {
        return jdbcTemplate.query(
                "SELECT * FROM tarifas WHERE activo = ? ORDER BY id", mapper, activo);
    }

    @Override
    public void update(Tarifa t) {
        String sql = """
            UPDATE tarifas SET aportes_gastos_varios = ?, fondo_reposicion = ?,
            aporte_social_por_socio = ?, total = ?, activo = ?,
            ultima_actualizacion = ? WHERE id = ?
            """;
        jdbcTemplate.update(sql,
                t.getAportesGastosVarios(), t.getFondoReposicion(),
                t.getAporteSocialPorSocio(), t.getTotal(), t.getActivo(),
                t.getUltimaActualizacion(), t.getId()
        );
    }

    @Override
    public boolean existsById(Long id) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM tarifas WHERE id = ?", Integer.class, id);
        return count != null && count > 0;
    }
}