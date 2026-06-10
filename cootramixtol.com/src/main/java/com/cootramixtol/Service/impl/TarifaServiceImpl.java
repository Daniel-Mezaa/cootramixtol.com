package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.TarifaRequest;
import com.cootramixtol.Dtos.response.TarifaResponse;
import com.cootramixtol.Entity.Tarifa;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Exception.ResourceNotFoundException;
import com.cootramixtol.Repository.TarifaRepository;
import com.cootramixtol.Service.TarifaService;
import com.cootramixtol.Util.ConsecutivoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TarifaServiceImpl implements TarifaService {

    private final TarifaRepository tarifaRepository;
    private final ConsecutivoUtil consecutivoUtil;

    @Autowired
    public TarifaServiceImpl(TarifaRepository tarifaRepository,
                             ConsecutivoUtil consecutivoUtil) {
        this.tarifaRepository = tarifaRepository;
        this.consecutivoUtil = consecutivoUtil;
    }

    @Override
    @Transactional
    public TarifaResponse crear(TarifaRequest request) {
        Tarifa tarifa = new Tarifa();
        tarifa.setId(consecutivoUtil.siguienteValor("tarifas"));
        tarifa.setAportesGastosVarios(request.getAportesGastosVarios());
        tarifa.setFondoReposicion(request.getFondoReposicion());
        tarifa.setAporteSocialPorSocio(request.getAporteSocialPorSocio());
        tarifa.setTotal(
                request.getAportesGastosVarios()
                        .add(request.getFondoReposicion())
                        .add(request.getAporteSocialPorSocio())
        );
        tarifa.setActivo(true);
        tarifa.setFechaRegistro(LocalDateTime.now());
        tarifa.setUltimaActualizacion(LocalDateTime.now());

        tarifaRepository.save(tarifa);
        return toResponse(tarifa);
    }

    @Override
    public TarifaResponse buscarPorId(Long id) {
        return tarifaRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tarifa no encontrada con id: " + id));
    }

    @Override
    public List<TarifaResponse> listar() {
        return tarifaRepository.findAll()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TarifaResponse inactivar(Long id) {
        Tarifa tarifa = tarifaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tarifa no encontrada con id: " + id));

        if (!tarifa.getActivo()) {
            throw new BusinessException("La tarifa ya está inactiva", HttpStatus.BAD_REQUEST);
        }

        tarifa.setActivo(false);
        tarifa.setUltimaActualizacion(LocalDateTime.now());
        tarifaRepository.update(tarifa);
        return toResponse(tarifa);
    }

    private TarifaResponse toResponse(Tarifa t) {
        TarifaResponse r = new TarifaResponse();
        r.setId(t.getId());
        r.setAportesGastosVarios(t.getAportesGastosVarios());
        r.setFondoReposicion(t.getFondoReposicion());
        r.setAporteSocialPorSocio(t.getAporteSocialPorSocio());
        r.setTotal(t.getTotal());
        r.setActivo(t.getActivo());
        r.setFechaRegistro(t.getFechaRegistro());
        r.setUltimaActualizacion(t.getUltimaActualizacion());
        return r;
    }
}