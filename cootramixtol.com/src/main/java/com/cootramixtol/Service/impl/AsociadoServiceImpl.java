package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.AsociadoRequest;
import com.cootramixtol.Dtos.response.AsociadoResponse;
import com.cootramixtol.Entity.Asociado;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Exception.ResourceNotFoundException;
import com.cootramixtol.Repository.AsociadoRepository;
import com.cootramixtol.Service.AsociadoService;
import com.cootramixtol.Util.SanitizerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AsociadoServiceImpl implements AsociadoService {

    private final AsociadoRepository asociadoRepository;
    private final SanitizerUtil sanitizerUtil;

    @Autowired
    public AsociadoServiceImpl(AsociadoRepository asociadoRepository,
                               SanitizerUtil sanitizerUtil) {
        this.asociadoRepository = asociadoRepository;
        this.sanitizerUtil = sanitizerUtil;
    }

    @Override
    @Transactional
    public AsociadoResponse crear(AsociadoRequest request) {
        String id = sanitizerUtil.sanitizarIdentificacion(request.getIdentificacion());

        if (asociadoRepository.existsByIdentificacion(id)) {
            throw new BusinessException(
                    "Ya existe un asociado con la identificación: " + id,
                    HttpStatus.BAD_REQUEST);
        }
        if (asociadoRepository.existsByCelular(request.getCelular(), "")) {
            throw new BusinessException(
                    "El celular ya está registrado", HttpStatus.BAD_REQUEST);
        }
        if (asociadoRepository.existsByCorreo(request.getCorreo(), "")) {
            throw new BusinessException(
                    "El correo ya está registrado", HttpStatus.BAD_REQUEST);
        }

        Asociado asociado = new Asociado();
        asociado.setIdentificacion(id);
        asociado.setNombres(sanitizerUtil.sanitizarTexto(request.getNombres()));
        asociado.setCelular(request.getCelular());
        asociado.setCorreo(sanitizerUtil.sanitizarCorreo(request.getCorreo()));
        asociado.setFechaNacimiento(request.getFechaNacimiento());
        asociado.setFechaIngreso(request.getFechaIngreso());
        asociado.setActivo(true);
        asociado.setFechaRegistro(LocalDateTime.now());
        asociado.setUltimaActualizacion(LocalDateTime.now());

        asociadoRepository.save(asociado);
        return toResponse(asociado);
    }

    @Override
    public AsociadoResponse buscarPorIdentificacion(String identificacion) {
        return asociadoRepository.findByIdentificacion(identificacion)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Asociado no encontrado con identificación: " + identificacion));
    }

    @Override
    public List<AsociadoResponse> filtrar(String nombres, Boolean activo) {
        return asociadoRepository.findByFiltros(nombres, activo)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AsociadoResponse actualizar(String identificacion, AsociadoRequest request) {
        Asociado asociado = asociadoRepository.findByIdentificacion(identificacion)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Asociado no encontrado con identificación: " + identificacion));

        if (asociadoRepository.existsByCelular(request.getCelular(), identificacion)) {
            throw new BusinessException("El celular ya está en uso", HttpStatus.BAD_REQUEST);
        }
        if (asociadoRepository.existsByCorreo(request.getCorreo(), identificacion)) {
            throw new BusinessException("El correo ya está en uso", HttpStatus.BAD_REQUEST);
        }

        asociado.setNombres(sanitizerUtil.sanitizarTexto(request.getNombres()));
        asociado.setCelular(request.getCelular());
        asociado.setCorreo(sanitizerUtil.sanitizarCorreo(request.getCorreo()));
        asociado.setFechaNacimiento(request.getFechaNacimiento());
        asociado.setFechaIngreso(request.getFechaIngreso());
        asociado.setUltimaActualizacion(LocalDateTime.now());

        asociadoRepository.update(asociado);
        return toResponse(asociado);
    }

    private AsociadoResponse toResponse(Asociado a) {
        AsociadoResponse r = new AsociadoResponse();
        r.setIdentificacion(a.getIdentificacion());
        r.setNombres(a.getNombres());
        r.setCelular(a.getCelular());
        r.setCorreo(a.getCorreo());
        r.setFechaNacimiento(a.getFechaNacimiento());
        r.setFechaIngreso(a.getFechaIngreso());
        r.setActivo(a.getActivo());
        r.setFechaRegistro(a.getFechaRegistro());
        r.setUltimaActualizacion(a.getUltimaActualizacion());
        return r;
    }
}
