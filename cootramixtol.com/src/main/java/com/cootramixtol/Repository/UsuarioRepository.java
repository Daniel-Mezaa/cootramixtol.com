package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Usuario;
import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> findByIdentificacion(String identificacion);
    boolean existsByIdentificacion(String identificacion);
}