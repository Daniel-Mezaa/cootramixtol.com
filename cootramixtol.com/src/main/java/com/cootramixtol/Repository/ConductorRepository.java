package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Conductor;
import java.util.List;
import java.util.Optional;

public interface ConductorRepository {
    void save(Conductor conductor);
    Optional<Conductor> findByIdentificacion(String identificacion);
    List<Conductor> findAll();
    List<Conductor> findByFiltros(String nombres, Boolean activo);
    void update(Conductor conductor);
    boolean existsByIdentificacion(String identificacion);
    boolean existsByNumeroLicencia(String numeroLicencia, String identificacionExcluir);
    boolean tienVehiculoAsignado(String identificacion);
}