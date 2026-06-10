package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Vehiculo;
import com.cootramixtol.Enums.TipoVehiculo;
import com.cootramixtol.Repository.VehiculoRepository;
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
public class VehiculoRepositoryImpl implements VehiculoRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public VehiculoRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Vehiculo> mapper = new RowMapper<Vehiculo>() {
        @Override
        public Vehiculo mapRow(ResultSet rs, int rowNum) throws SQLException {
            Vehiculo v = new Vehiculo();
            v.setPlaca(rs.getString("placa"));
            v.setConductorId(rs.getString("conductor_id"));
            v.setTipo(TipoVehiculo.valueOf(rs.getString("tipo")));
            v.setMarca(rs.getString("marca"));
            v.setModelo(rs.getInt("modelo"));
            v.setCapacidadPasajeros(rs.getInt("capacidad_pasajeros"));
            v.setColor(rs.getString("color"));
            v.setTarjetaPropiedad(rs.getString("tarjeta_propiedad"));
            v.setTarifaId(rs.getLong("tarifa_id"));
            v.setActivo(rs.getBoolean("activo"));
            v.setVigenciaSoat(rs.getDate("vigencia_soat").toLocalDate());
            v.setVigenciaRtm(rs.getDate("vigencia_rtm").toLocalDate());
            v.setFechaIngreso(rs.getDate("fecha_ingreso").toLocalDate());
            v.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            v.setUltimaActualizacion(rs.getTimestamp("ultima_actualizacion").toLocalDateTime());
            return v;
        }
    };

    @Override
    public void save(Vehiculo v) {
        String sql = """
            INSERT INTO vehiculos
            (placa, conductor_id, tipo, marca, modelo, capacidad_pasajeros, color,
            tarjeta_propiedad, tarifa_id, activo, vigencia_soat, vigencia_rtm,
            fecha_ingreso, fecha_registro, ultima_actualizacion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql,
                v.getPlaca(), v.getConductorId(), v.getTipo().name(), v.getMarca(),
                v.getModelo(), v.getCapacidadPasajeros(), v.getColor(), v.getTarjetaPropiedad(),
                v.getTarifaId(), v.getActivo(), v.getVigenciaSoat(), v.getVigenciaRtm(),
                v.getFechaIngreso(), v.getFechaRegistro(), v.getUltimaActualizacion()
        );
    }

    @Override
    public Optional<Vehiculo> findByPlaca(String placa) {
        String sql = "SELECT * FROM vehiculos WHERE placa = ?";
        List<Vehiculo> lista = jdbcTemplate.query(sql, mapper, placa);
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Vehiculo> findAll() {
        return jdbcTemplate.query("SELECT * FROM vehiculos ORDER BY placa", mapper);
    }

    @Override
    public List<Vehiculo> findByFiltros(String placa, String tipo) {
        StringBuilder sql = new StringBuilder("SELECT * FROM vehiculos WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (placa != null && !placa.isBlank()) {
            sql.append(" AND placa LIKE ?");
            params.add("%" + placa + "%");
        }
        if (tipo != null && !tipo.isBlank()) {
            sql.append(" AND tipo = ?");
            params.add(tipo.toUpperCase());
        }
        sql.append(" ORDER BY placa");
        return jdbcTemplate.query(sql.toString(), mapper, params.toArray());
    }

    @Override
    public void update(Vehiculo v) {
        String sql = """
            UPDATE vehiculos SET conductor_id = ?, tipo = ?, marca = ?, modelo = ?,
            capacidad_pasajeros = ?, color = ?, tarjeta_propiedad = ?, tarifa_id = ?,
            activo = ?, vigencia_soat = ?, vigencia_rtm = ?, fecha_ingreso = ?,
            ultima_actualizacion = ? WHERE placa = ?
            """;
        jdbcTemplate.update(sql,
                v.getConductorId(), v.getTipo().name(), v.getMarca(), v.getModelo(),
                v.getCapacidadPasajeros(), v.getColor(), v.getTarjetaPropiedad(), v.getTarifaId(),
                v.getActivo(), v.getVigenciaSoat(), v.getVigenciaRtm(), v.getFechaIngreso(),
                v.getUltimaActualizacion(), v.getPlaca()
        );
    }

    @Override
    public boolean existsByPlaca(String placa) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM vehiculos WHERE placa = ?", Integer.class, placa);
        return count != null && count > 0;
    }

    @Override
    public boolean existsByTarjetaPropiedad(String tarjetaPropiedad, String placaExcluir) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM vehiculos WHERE tarjeta_propiedad = ? AND placa != ?",
                Integer.class, tarjetaPropiedad, placaExcluir);
        return count != null && count > 0;
    }

    @Override
    public boolean conductorYaAsignado(String conductorId, String placaExcluir) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM vehiculos WHERE conductor_id = ? AND placa != ? AND activo = 1",
                Integer.class, conductorId, placaExcluir);
        return count != null && count > 0;
    }
}