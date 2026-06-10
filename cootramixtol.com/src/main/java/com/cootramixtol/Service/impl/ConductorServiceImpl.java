package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.ConductorRequest;
import com.cootramixtol.Dtos.response.ConductorResponse;
import com.cootramixtol.Entity.Conductor;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Exception.ResourceNotFoundException;
import com.cootramixtol.Repository.ConductorRepository;
import com.cootramixtol.Service.ConductorService;
import com.cootramixtol.Util.SanitizerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConductorServiceImpl implements ConductorService {

    private final ConductorRepository conductorRepository;
    private final SanitizerUtil sanitizerUtil;

    @Autowired
    public ConductorServiceImpl(ConductorRepository conductorRepository,
                                SanitizerUtil sanitizerUtil) {
        this.conductorRepository = conductorRepository;
        this.sanitizerUtil = sanitizerUtil;
    }

    @Override
    @Transactional
    public ConductorResponse crear(ConductorRequest request) {
        String id = sanitizerUtil.sanitizarIdentificacion(request.getIdentificacion());

        if (conductorRepository.existsByIdentificacion(id)) {
            throw new BusinessException(
                    "Ya existe un conductor con la identificación: " + id,
                    HttpStatus.BAD_REQUEST);
        }
        if (conductorRepository.existsByNumeroLicencia(request.getNumeroLicencia(), "")) {
            throw new BusinessException(
                    "El número de licencia ya está registrado", HttpStatus.BAD_REQUEST);
        }

        Conductor conductor = new Conductor();
        conductor.setIdentificacion(id);
        conductor.setNombres(sanitizerUtil.sanitizarTexto(request.getNombres()));
        conductor.setFechaNacimiento(request.getFechaNacimiento());
        conductor.setActivo(true);
        conductor.setNumeroLicencia(sanitizerUtil.sanitizar(request.getNumeroLicencia()));
        conductor.setCategoriaLicencia(request.getCategoriaLicencia());
        conductor.setVigenciaLicencia(request.getVigenciaLicencia());
        conductor.setCelular(request.getCelular());
        conductor.setCorreo(sanitizerUtil.sanitizarCorreo(request.getCorreo()));
        conductor.setFechaRegistro(LocalDateTime.now());
        conductor.setUltimaActualizacion(LocalDateTime.now());

        conductorRepository.save(conductor);
        return toResponse(conductor);
    }

    @Override
    public ConductorResponse buscarPorIdentificacion(String identificacion) {
        return conductorRepository.findByIdentificacion(identificacion)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Conductor no encontrado con identificación: " + identificacion));
    }

    @Override
    public List<ConductorResponse> filtrar(String nombres, Boolean activo) {
        return conductorRepository.findByFiltros(nombres, activo)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ConductorResponse actualizar(String identificacion, ConductorRequest request) {
        Conductor conductor = conductorRepository.findByIdentificacion(identificacion)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Conductor no encontrado con identificación: " + identificacion));

        if (conductorRepository.existsByNumeroLicencia(request.getNumeroLicencia(), identificacion)) {
            throw new BusinessException(
                    "El número de licencia ya está en uso", HttpStatus.BAD_REQUEST);
        }

        conductor.setNombres(sanitizerUtil.sanitizarTexto(request.getNombres()));
        conductor.setFechaNacimiento(request.getFechaNacimiento());
        conductor.setNumeroLicencia(sanitizerUtil.sanitizar(request.getNumeroLicencia()));
        conductor.setCategoriaLicencia(request.getCategoriaLicencia());
        conductor.setVigenciaLicencia(request.getVigenciaLicencia());
        conductor.setCelular(request.getCelular());
        conductor.setCorreo(sanitizerUtil.sanitizarCorreo(request.getCorreo()));
        conductor.setUltimaActualizacion(LocalDateTime.now());

        conductorRepository.update(conductor);
        return toResponse(conductor);
    }

    private ConductorResponse toResponse(Conductor c) {
        ConductorResponse r = new ConductorResponse();
        r.setIdentificacion(c.getIdentificacion());
        r.setNombres(c.getNombres());
        r.setFechaNacimiento(c.getFechaNacimiento());
        r.setActivo(c.getActivo());
        r.setNumeroLicencia(c.getNumeroLicencia());
        r.setCategoriaLicencia(c.getCategoriaLicencia());
        r.setVigenciaLicencia(c.getVigenciaLicencia());
        r.setCelular(c.getCelular());
        r.setCorreo(c.getCorreo());
        r.setFechaRegistro(c.getFechaRegistro());
        r.setUltimaActualizacion(c.getUltimaActualizacion());
        return r;
    }
}