package com.cootramixtol.Repository;

import com.cootramixtol.Entity.Vehiculo;
import java.util.List;
import java.util.Optional;

public interface VehiculoRepository {
    void save(Vehiculo vehiculo);
    Optional<Vehiculo> findByPlaca(String placa);
    List<Vehiculo> findAll();
    List<Vehiculo> findByFiltros(String placa, String tipo);
    void update(Vehiculo vehiculo);
    boolean existsByPlaca(String placa);
    boolean existsByTarjetaPropiedad(String tarjetaPropiedad, String placaExcluir);
    boolean conductorYaAsignado(String conductorId, String placaExcluir);
}