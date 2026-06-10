package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.VehiculoRequest;
import com.cootramixtol.Dtos.response.VehiculoResponse;
import com.cootramixtol.Entity.Vehiculo;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Exception.ResourceNotFoundException;
import com.cootramixtol.Repository.ConductorRepository;
import com.cootramixtol.Repository.TarifaRepository;
import com.cootramixtol.Repository.VehiculoRepository;
import com.cootramixtol.Service.VehiculoService;
import com.cootramixtol.Util.SanitizerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final ConductorRepository conductorRepository;
    private final TarifaRepository tarifaRepository;
    private final SanitizerUtil sanitizerUtil;

    @Autowired
    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository,
                               ConductorRepository conductorRepository,
                               TarifaRepository tarifaRepository,
                               SanitizerUtil sanitizerUtil) {
        this.vehiculoRepository = vehiculoRepository;
        this.conductorRepository = conductorRepository;
        this.tarifaRepository = tarifaRepository;
        this.sanitizerUtil = sanitizerUtil;
    }

    @Override
    @Transactional
    public VehiculoResponse crear(VehiculoRequest request) {
        String placa = sanitizerUtil.sanitizarPlaca(request.getPlaca());

        if (vehiculoRepository.existsByPlaca(placa)) {
            throw new BusinessException(
                    "Ya existe un vehículo con la placa: " + placa, HttpStatus.BAD_REQUEST);
        }
        if (!conductorRepository.existsByIdentificacion(request.getConductorId())) {
            throw new BusinessException(
                    "El conductor no existe", HttpStatus.BAD_REQUEST);
        }
        if (vehiculoRepository.conductorYaAsignado(request.getConductorId(), "")) {
            throw new BusinessException(
                    "El conductor ya está asignado a otro vehículo", HttpStatus.BAD_REQUEST);
        }
        if (!tarifaRepository.existsById(request.getTarifaId())) {
            throw new BusinessException(
                    "La tarifa no existe", HttpStatus.BAD_REQUEST);
        }
        if (vehiculoRepository.existsByTarjetaPropiedad(request.getTarjetaPropiedad(), "")) {
            throw new BusinessException(
                    "La tarjeta de propiedad ya está registrada", HttpStatus.BAD_REQUEST);
        }

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca(placa);
        vehiculo.setConductorId(request.getConductorId());
        vehiculo.setTipo(request.getTipo());
        vehiculo.setMarca(sanitizerUtil.sanitizarTexto(request.getMarca()));
        vehiculo.setModelo(request.getModelo());
        vehiculo.setCapacidadPasajeros(request.getCapacidadPasajeros());
        vehiculo.setColor(sanitizerUtil.sanitizarTexto(request.getColor()));
        vehiculo.setTarjetaPropiedad(sanitizerUtil.sanitizar(request.getTarjetaPropiedad()));
        vehiculo.setTarifaId(request.getTarifaId());
        vehiculo.setActivo(true);
        vehiculo.setVigenciaSoat(request.getVigenciaSoat());
        vehiculo.setVigenciaRtm(request.getVigenciaRtm());
        vehiculo.setFechaIngreso(request.getFechaIngreso());
        vehiculo.setFechaRegistro(LocalDateTime.now());
        vehiculo.setUltimaActualizacion(LocalDateTime.now());

        vehiculoRepository.save(vehiculo);
        return toResponse(vehiculo);
    }

    @Override
    public VehiculoResponse buscarPorPlaca(String placa) {
        return vehiculoRepository.findByPlaca(placa.toUpperCase())
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehículo no encontrado con placa: " + placa));
    }

    @Override
    public List<VehiculoResponse> filtrar(String placa, String tipo) {
        return vehiculoRepository.findByFiltros(placa, tipo)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public VehiculoResponse actualizar(String placa, VehiculoRequest request) {
        Vehiculo vehiculo = vehiculoRepository.findByPlaca(placa.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehículo no encontrado con placa: " + placa));

        if (!conductorRepository.existsByIdentificacion(request.getConductorId())) {
            throw new BusinessException("El conductor no existe", HttpStatus.BAD_REQUEST);
        }
        if (vehiculoRepository.conductorYaAsignado(request.getConductorId(), placa)) {
            throw new BusinessException(
                    "El conductor ya está asignado a otro vehículo", HttpStatus.BAD_REQUEST);
        }
        if (vehiculoRepository.existsByTarjetaPropiedad(request.getTarjetaPropiedad(), placa)) {
            throw new BusinessException(
                    "La tarjeta de propiedad ya está en uso", HttpStatus.BAD_REQUEST);
        }
        if (!tarifaRepository.existsById(request.getTarifaId())) {
            throw new BusinessException("La tarifa no existe", HttpStatus.BAD_REQUEST);
        }

        vehiculo.setConductorId(request.getConductorId());
        vehiculo.setTipo(request.getTipo());
        vehiculo.setMarca(sanitizerUtil.sanitizarTexto(request.getMarca()));
        vehiculo.setModelo(request.getModelo());
        vehiculo.setCapacidadPasajeros(request.getCapacidadPasajeros());
        vehiculo.setColor(sanitizerUtil.sanitizarTexto(request.getColor()));
        vehiculo.setTarjetaPropiedad(sanitizerUtil.sanitizar(request.getTarjetaPropiedad()));
        vehiculo.setTarifaId(request.getTarifaId());
        vehiculo.setVigenciaSoat(request.getVigenciaSoat());
        vehiculo.setVigenciaRtm(request.getVigenciaRtm());
        vehiculo.setFechaIngreso(request.getFechaIngreso());
        vehiculo.setUltimaActualizacion(LocalDateTime.now());

        vehiculoRepository.update(vehiculo);
        return toResponse(vehiculo);
    }

    private VehiculoResponse toResponse(Vehiculo v) {
        VehiculoResponse r = new VehiculoResponse();
        r.setPlaca(v.getPlaca());
        r.setConductorId(v.getConductorId());
        r.setTipo(v.getTipo());
        r.setMarca(v.getMarca());
        r.setModelo(v.getModelo());
        r.setCapacidadPasajeros(v.getCapacidadPasajeros());
        r.setColor(v.getColor());
        r.setTarjetaPropiedad(v.getTarjetaPropiedad());
        r.setTarifaId(v.getTarifaId());
        r.setActivo(v.getActivo());
        r.setVigenciaSoat(v.getVigenciaSoat());
        r.setVigenciaRtm(v.getVigenciaRtm());
        r.setFechaIngreso(v.getFechaIngreso());
        r.setFechaRegistro(v.getFechaRegistro());
        r.setUltimaActualizacion(v.getUltimaActualizacion());
        return r;
    }
}