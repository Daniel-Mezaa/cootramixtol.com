package com.cootramixtol.Service;

import com.cootramixtol.Dtos.request.ConductorRequest;
import com.cootramixtol.Dtos.response.ConductorResponse;
import java.util.List;

public interface ConductorService {
    ConductorResponse crear(ConductorRequest request);
    ConductorResponse buscarPorIdentificacion(String identificacion);
    List<ConductorResponse> filtrar(String nombres, Boolean activo);
    ConductorResponse actualizar(String identificacion, ConductorRequest request);
}