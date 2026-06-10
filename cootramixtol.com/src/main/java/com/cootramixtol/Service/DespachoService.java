package com.cootramixtol.Service;

import com.cootramixtol.Dtos.request.DespachoRequest;
import com.cootramixtol.Dtos.response.DespachoResponse;
import java.time.LocalDate;
import java.util.List;

public interface DespachoService {
    DespachoResponse crear(DespachoRequest request);
    List<DespachoResponse> filtrar(LocalDate fecha, String vehiculoPlaca, String ruta);
}