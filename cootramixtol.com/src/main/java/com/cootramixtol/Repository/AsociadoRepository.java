package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Asociado;
import java.util.List;
import java.util.Optional;

public interface AsociadoRepository {
    void save(Asociado asociado);
    Optional<Asociado> findByIdentificacion(String identificacion);
    List<Asociado> findAll();
    List<Asociado> findByFiltros(String nombres, Boolean activo);
    void update(Asociado asociado);
    boolean existsByIdentificacion(String identificacion);
    boolean existsByCelular(String celular, String identificacionExcluir);
    boolean existsByCorreo(String correo, String identificacionExcluir);
}