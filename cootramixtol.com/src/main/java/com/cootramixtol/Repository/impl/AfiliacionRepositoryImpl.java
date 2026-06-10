package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Afiliacion;
import com.cootramixtol.Enums.EstadoAfiliacion;
import com.cootramixtol.Repository.AfiliacionRepository;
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
public class AfiliacionRepositoryImpl implements AfiliacionRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AfiliacionRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Afiliacion> mapper = new RowMapper<Afiliacion>() {
        @Override
        public Afiliacion mapRow(ResultSet rs, int rowNum) throws SQLException {
            Afiliacion a = new Afiliacion();
            a.setId(rs.getLong("id"));
            a.setAsociadoId(rs.getString("asociado_id"));
            a.setVehiculoPlaca(rs.getString("vehiculo_placa"));
            a.setFechaAfiliacion(rs.getDate("fecha_afiliacion").toLocalDate());
            if (rs.getDate("fecha_fin_afiliacion") != null) {
                a.setFechaFinAfiliacion(rs.getDate("fecha_fin_afiliacion").toLocalDate());
            }
            a.setEstado(EstadoAfiliacion.valueOf(rs.getString("estado")));
            a.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            a.setUltimaActualizacion(rs.getTimestamp("ultima_actualizacion").toLocalDateTime());
            return a;
        }
    };

    @Override
    public void save(Afiliacion a) {
        String sql = """
            INSERT INTO afiliaciones
            (id, asociado_id, vehiculo_placa, fecha_afiliacion, fecha_fin_afiliacion,
            estado, fecha_registro, ultima_actualizacion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql,
                a.getId(), a.getAsociadoId(), a.getVehiculoPlaca(), a.getFechaAfiliacion(),
                a.getFechaFinAfiliacion(), a.getEstado().name(),
                a.getFechaRegistro(), a.getUltimaActualizacion()
        );
    }

    @Override
    public Optional<Afiliacion> findById(Long id) {
        String sql = "SELECT * FROM afiliaciones WHERE id = ?";
        List<Afiliacion> lista = jdbcTemplate.query(sql, mapper, id);
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Afiliacion> findByFiltros(String asociadoId, String vehiculoPlaca) {
        StringBuilder sql = new StringBuilder("SELECT * FROM afiliaciones WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (asociadoId != null && !asociadoId.isBlank()) {
            sql.append(" AND asociado_id = ?");
            params.add(asociadoId);
        }
        if (vehiculoPlaca != null && !vehiculoPlaca.isBlank()) {
            sql.append(" AND vehiculo_placa = ?");
            params.add(vehiculoPlaca.toUpperCase());
        }
        sql.append(" ORDER BY fecha_registro DESC");
        return jdbcTemplate.query(sql.toString(), mapper, params.toArray());
    }

    @Override
    public void update(Afiliacion a) {
        String sql = """
            UPDATE afiliaciones SET fecha_fin_afiliacion = ?, estado = ?,
            ultima_actualizacion = ? WHERE id = ?
            """;
        jdbcTemplate.update(sql,
                a.getFechaFinAfiliacion(), a.getEstado().name(),
                a.getUltimaActualizacion(), a.getId()
        );
    }

    @Override
    public boolean tieneAfiliacionActiva(String vehiculoPlaca) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM afiliaciones WHERE vehiculo_placa = ? AND estado = 'ACTIVA'",
                Integer.class, vehiculoPlaca);
        return count != null && count > 0;
    }
}
