package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.AfiliacionRequest;
import com.cootramixtol.Dtos.response.AfiliacionResponse;
import com.cootramixtol.Entity.Afiliacion;
import com.cootramixtol.Enums.EstadoAfiliacion;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Exception.ResourceNotFoundException;
import com.cootramixtol.Repository.AfiliacionRepository;
import com.cootramixtol.Repository.AsociadoRepository;
import com.cootramixtol.Repository.VehiculoRepository;
import com.cootramixtol.Service.AfiliacionService;
import com.cootramixtol.Util.ConsecutivoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AfiliacionServiceImpl implements AfiliacionService {

    private final AfiliacionRepository afiliacionRepository;
    private final AsociadoRepository asociadoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ConsecutivoUtil consecutivoUtil;

    @Autowired
    public AfiliacionServiceImpl(AfiliacionRepository afiliacionRepository,
                                 AsociadoRepository asociadoRepository,
                                 VehiculoRepository vehiculoRepository,
                                 ConsecutivoUtil consecutivoUtil) {
        this.afiliacionRepository = afiliacionRepository;
        this.asociadoRepository = asociadoRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.consecutivoUtil = consecutivoUtil;
    }

    @Override
    @Transactional
    public AfiliacionResponse crear(AfiliacionRequest request) {
        if (!asociadoRepository.existsByIdentificacion(request.getAsociadoId())) {
            throw new BusinessException("El asociado no existe", HttpStatus.BAD_REQUEST);
        }
        if (!vehiculoRepository.existsByPlaca(request.getVehiculoPlaca().toUpperCase())) {
            throw new BusinessException("El vehículo no existe", HttpStatus.BAD_REQUEST);
        }
        if (afiliacionRepository.tieneAfiliacionActiva(request.getVehiculoPlaca().toUpperCase())) {
            throw new BusinessException(
                    "El vehículo ya tiene una afiliación activa", HttpStatus.BAD_REQUEST);
        }

        Afiliacion afiliacion = new Afiliacion();
        afiliacion.setId(consecutivoUtil.siguienteValor("afiliaciones"));
        afiliacion.setAsociadoId(request.getAsociadoId());
        afiliacion.setVehiculoPlaca(request.getVehiculoPlaca().toUpperCase());
        afiliacion.setFechaAfiliacion(request.getFechaAfiliacion());
        afiliacion.setFechaFinAfiliacion(null);
        afiliacion.setEstado(EstadoAfiliacion.ACTIVA);
        afiliacion.setFechaRegistro(LocalDateTime.now());
        afiliacion.setUltimaActualizacion(LocalDateTime.now());

        afiliacionRepository.save(afiliacion);
        return toResponse(afiliacion);
    }

    @Override
    public AfiliacionResponse buscarPorId(Long id) {
        return afiliacionRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Afiliación no encontrada con id: " + id));
    }

    @Override
    public List<AfiliacionResponse> filtrar(String asociadoId, String vehiculoPlaca) {
        return afiliacionRepository.findByFiltros(asociadoId, vehiculoPlaca)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AfiliacionResponse desafiliar(Long id) {
        Afiliacion afiliacion = afiliacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Afiliación no encontrada con id: " + id));

        if (afiliacion.getEstado() == EstadoAfiliacion.FINALIZADA) {
            throw new BusinessException(
                    "La afiliación ya está finalizada", HttpStatus.BAD_REQUEST);
        }

        afiliacion.setFechaFinAfiliacion(LocalDate.now());
        afiliacion.setEstado(EstadoAfiliacion.FINALIZADA);
        afiliacion.setUltimaActualizacion(LocalDateTime.now());

        afiliacionRepository.update(afiliacion);
        return toResponse(afiliacion);
    }

    private AfiliacionResponse toResponse(Afiliacion a) {
        AfiliacionResponse r = new AfiliacionResponse();
        r.setId(a.getId());
        r.setAsociadoId(a.getAsociadoId());
        r.setVehiculoPlaca(a.getVehiculoPlaca());
        r.setFechaAfiliacion(a.getFechaAfiliacion());
        r.setFechaFinAfiliacion(a.getFechaFinAfiliacion());
        r.setEstado(a.getEstado());
        r.setFechaRegistro(a.getFechaRegistro());
        r.setUltimaActualizacion(a.getUltimaActualizacion());
        return r;
    }
}