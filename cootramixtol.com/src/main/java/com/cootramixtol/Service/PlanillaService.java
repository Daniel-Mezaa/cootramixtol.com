package com.cootramixtol.Service;

import com.cootramixtol.Dtos.request.PlanillaRequest;
import com.cootramixtol.Dtos.request.PlanillaMasivaRequest;
import com.cootramixtol.Dtos.response.PlanillaResponse;
import java.time.LocalDate;
import java.util.List;

public interface PlanillaService {
    PlanillaResponse crear(PlanillaRequest request, String registradoPor);
    List<PlanillaResponse> crearMasiva(PlanillaMasivaRequest request, String registradoPor);
    PlanillaResponse buscarPorNumero(Long numero);
    List<PlanillaResponse> filtrar(LocalDate fecha, String vehiculoPlaca, String estado);
    PlanillaResponse actualizar(Long numero, String conductorId, Long tarifaId, String estado);
}