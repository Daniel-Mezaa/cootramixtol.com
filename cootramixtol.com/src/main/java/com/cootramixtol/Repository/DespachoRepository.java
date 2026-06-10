package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Despacho;
import java.time.LocalDate;
import java.util.List;

public interface DespachoRepository {
    void save(Despacho despacho);
    List<Despacho> findByFiltros(LocalDate fecha, String vehiculoPlaca, String ruta);
}