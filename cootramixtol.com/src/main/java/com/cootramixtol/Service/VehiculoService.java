package com.cootramixtol.Service;

import com.cootramixtol.Dtos.request.VehiculoRequest;
import com.cootramixtol.Dtos.response.VehiculoResponse;
import java.util.List;

public interface VehiculoService {
    VehiculoResponse crear(VehiculoRequest request);
    VehiculoResponse buscarPorPlaca(String placa);
    List<VehiculoResponse> filtrar(String placa, String tipo);
    VehiculoResponse actualizar(String placa, VehiculoRequest request);
}
