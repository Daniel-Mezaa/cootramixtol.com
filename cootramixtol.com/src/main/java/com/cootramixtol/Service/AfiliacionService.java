package com.cootramixtol.Service;

import com.cootramixtol.Dtos.request.AfiliacionRequest;
import com.cootramixtol.Dtos.response.AfiliacionResponse;
import java.util.List;

public interface AfiliacionService {
    AfiliacionResponse crear(AfiliacionRequest request);
    AfiliacionResponse buscarPorId(Long id);
    List<AfiliacionResponse> filtrar(String asociadoId, String vehiculoPlaca);
    AfiliacionResponse desafiliar(Long id);
}