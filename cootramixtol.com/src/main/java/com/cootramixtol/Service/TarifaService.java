package com.cootramixtol.Service;

import com.cootramixtol.Dtos.request.TarifaRequest;
import com.cootramixtol.Dtos.response.TarifaResponse;
import java.util.List;

public interface TarifaService {
    TarifaResponse crear(TarifaRequest request);
    TarifaResponse buscarPorId(Long id);
    List<TarifaResponse> listar();
    TarifaResponse inactivar(Long id);
}