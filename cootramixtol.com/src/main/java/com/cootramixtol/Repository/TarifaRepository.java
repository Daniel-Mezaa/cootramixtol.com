package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Tarifa;
import java.util.List;
import java.util.Optional;

public interface TarifaRepository {
    void save(Tarifa tarifa);
    Optional<Tarifa> findById(Long id);
    List<Tarifa> findAll();
    List<Tarifa> findByActivo(Boolean activo);
    void update(Tarifa tarifa);
    boolean existsById(Long id);
}