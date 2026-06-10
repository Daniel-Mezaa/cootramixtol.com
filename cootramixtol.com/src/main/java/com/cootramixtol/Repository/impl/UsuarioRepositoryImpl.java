package com.cootramixtol.Repository.impl;

import com.cootramixtol.Entity.Usuario;
import com.cootramixtol.Enums.RolUsuario;
import com.cootramixtol.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UsuarioRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Usuario> usuarioMapper = new RowMapper<Usuario>() {
        @Override
        public Usuario mapRow(ResultSet rs, int rowNum) throws SQLException {
            Usuario u = new Usuario();
            u.setIdentificacion(rs.getString("identificacion"));
            u.setNombres(rs.getString("nombres"));
            u.setCorreo(rs.getString("correo"));
            u.setContrasena(rs.getString("contrasena"));
            u.setRol(RolUsuario.valueOf(rs.getString("rol")));
            u.setActivo(rs.getBoolean("activo"));
            u.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            u.setUltimaActualizacion(rs.getTimestamp("ultima_actualizacion").toLocalDateTime());
            return u;
        }
    };

    @Override
    public Optional<Usuario> findByIdentificacion(String identificacion) {
        String sql = "SELECT * FROM usuarios WHERE identificacion = ?";
        List<Usuario> lista = jdbcTemplate.query(sql, usuarioMapper, identificacion);
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public boolean existsByIdentificacion(String identificacion) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE identificacion = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, identificacion);
        return count != null && count > 0;
    }
}