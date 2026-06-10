package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Afiliacion;
import java.util.List;
import java.util.Optional;

public interface AfiliacionRepository {
    void save(Afiliacion afiliacion);
    Optional<Afiliacion> findById(Long id);
    List<Afiliacion> findByFiltros(String asociadoId, String vehiculoPlaca);
    void update(Afiliacion afiliacion);
    boolean tieneAfiliacionActiva(String vehiculoPlaca);
}