package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Planilla;
import com.cootramixtol.Enums.EstadoPlanilla;
import com.cootramixtol.Enums.TipoPlanilla;
import com.cootramixtol.Repository.PlanillaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PlanillaRepositoryImpl implements PlanillaRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public PlanillaRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Planilla> mapper = new RowMapper<Planilla>() {
        @Override
        public Planilla mapRow(ResultSet rs, int rowNum) throws SQLException {
            Planilla p = new Planilla();
            p.setNumero(rs.getLong("numero"));
            p.setFecha(rs.getDate("fecha").toLocalDate());
            p.setHora(rs.getTime("hora").toLocalTime());
            p.setConductorId(rs.getString("conductor_id"));
            p.setVehiculoPlaca(rs.getString("vehiculo_placa"));
            p.setTarifaId(rs.getLong("tarifa_id"));
            p.setTipoPlanilla(TipoPlanilla.valueOf(rs.getString("tipo_planilla")));
            p.setEstado(EstadoPlanilla.valueOf(rs.getString("estado")));
            p.setRegistradoPor(rs.getString("registrado_por"));
            p.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            p.setUltimaActualizacion(rs.getTimestamp("ultima_actualizacion").toLocalDateTime());
            return p;
        }
    };

    @Override
    public void save(Planilla p) {
        String sql = """
            INSERT INTO planillas
            (numero, fecha, hora, conductor_id, vehiculo_placa, tarifa_id,
            tipo_planilla, estado, registrado_por, fecha_registro, ultima_actualizacion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql,
                p.getNumero(), p.getFecha(), p.getHora(), p.getConductorId(),
                p.getVehiculoPlaca(), p.getTarifaId(), p.getTipoPlanilla().name(),
                p.getEstado().name(), p.getRegistradoPor(),
                p.getFechaRegistro(), p.getUltimaActualizacion()
        );
    }

    @Override
    public Optional<Planilla> findByNumero(Long numero) {
        String sql = "SELECT * FROM planillas WHERE numero = ?";
        List<Planilla> lista = jdbcTemplate.query(sql, mapper, numero);
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Planilla> findByFiltros(LocalDate fecha, String vehiculoPlaca, String estado) {
        StringBuilder sql = new StringBuilder("SELECT * FROM planillas WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (fecha != null) {
            sql.append(" AND fecha = ?");
            params.add(fecha);
        }
        if (vehiculoPlaca != null && !vehiculoPlaca.isBlank()) {
            sql.append(" AND vehiculo_placa = ?");
            params.add(vehiculoPlaca.toUpperCase());
        }
        if (estado != null && !estado.isBlank()) {
            sql.append(" AND estado = ?");
            params.add(estado.toUpperCase());
        }
        sql.append(" ORDER BY numero DESC");
        return jdbcTemplate.query(sql.toString(), mapper, params.toArray());
    }

    @Override
    public void update(Planilla p) {
        String sql = """
            UPDATE planillas SET conductor_id = ?, tarifa_id = ?, estado = ?,
            ultima_actualizacion = ? WHERE numero = ?
            """;
        jdbcTemplate.update(sql,
                p.getConductorId(), p.getTarifaId(), p.getEstado().name(),
                p.getUltimaActualizacion(), p.getNumero()
        );
    }

    @Override
    public boolean existsByNumero(Long numero) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM planillas WHERE numero = ?", Integer.class, numero);
        return count != null && count > 0;
    }
}