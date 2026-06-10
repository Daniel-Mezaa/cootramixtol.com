package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Planilla;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanillaRepository {
    void save(Planilla planilla);
    Optional<Planilla> findByNumero(Long numero);
    List<Planilla> findByFiltros(LocalDate fecha, String vehiculoPlaca, String estado);
    void update(Planilla planilla);
    boolean existsByNumero(Long numero);
}