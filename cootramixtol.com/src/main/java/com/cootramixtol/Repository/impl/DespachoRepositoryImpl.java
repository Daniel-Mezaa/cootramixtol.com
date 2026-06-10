package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Despacho;
import com.cootramixtol.Repository.DespachoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DespachoRepositoryImpl implements DespachoRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public DespachoRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Despacho> mapper = new RowMapper<Despacho>() {
        @Override
        public Despacho mapRow(ResultSet rs, int rowNum) throws SQLException {
            Despacho d = new Despacho();
            d.setId(rs.getLong("id"));
            d.setRuta(rs.getString("ruta"));
            d.setVehiculoPlaca(rs.getString("vehiculo_placa"));
            d.setHora(rs.getTime("hora").toLocalTime());
            d.setFecha(rs.getDate("fecha").toLocalDate());
            d.setNumeroPasajeros(rs.getInt("numero_pasajeros"));
            d.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            return d;
        }
    };

    @Override
    public void save(Despacho d) {
        String sql = """
            INSERT INTO despachos
            (id, ruta, vehiculo_placa, hora, fecha, numero_pasajeros, fecha_registro)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql,
                d.getId(), d.getRuta(), d.getVehiculoPlaca(), d.getHora(),
                d.getFecha(), d.getNumeroPasajeros(), d.getFechaRegistro()
        );
    }

    @Override
    public List<Despacho> findByFiltros(LocalDate fecha, String vehiculoPlaca, String ruta) {
        StringBuilder sql = new StringBuilder("SELECT * FROM despachos WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (fecha != null) {
            sql.append(" AND fecha = ?");
            params.add(fecha);
        }
        if (vehiculoPlaca != null && !vehiculoPlaca.isBlank()) {
            sql.append(" AND vehiculo_placa = ?");
            params.add(vehiculoPlaca.toUpperCase());
        }
        if (ruta != null && !ruta.isBlank()) {
            sql.append(" AND ruta LIKE ?");
            params.add("%" + ruta + "%");
        }
        sql.append(" ORDER BY fecha DESC, hora DESC");
        return jdbcTemplate.query(sql.toString(), mapper, params.toArray());
    }
}