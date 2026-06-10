package com.cootramixtol.Service;


import com.cootramixtol.Dtos.request.AsociadoRequest;
import com.cootramixtol.Dtos.response.AsociadoResponse;
import java.util.List;

public interface AsociadoService {
    AsociadoResponse crear(AsociadoRequest request);
    AsociadoResponse buscarPorIdentificacion(String identificacion);
    List<AsociadoResponse> filtrar(String nombres, Boolean activo);
    AsociadoResponse actualizar(String identificacion, AsociadoRequest request);
}