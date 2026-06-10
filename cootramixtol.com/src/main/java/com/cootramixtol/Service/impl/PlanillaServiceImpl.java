package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.PlanillaMasivaRequest;
import com.cootramixtol.Dtos.request.PlanillaRequest;
import com.cootramixtol.Dtos.response.PlanillaResponse;
import com.cootramixtol.Entity.Conductor;
import com.cootramixtol.Entity.Planilla;
import com.cootramixtol.Entity.Vehiculo;
import com.cootramixtol.Enums.EstadoPlanilla;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Exception.ResourceNotFoundException;
import com.cootramixtol.Repository.ConductorRepository;
import com.cootramixtol.Repository.PlanillaRepository;
import com.cootramixtol.Repository.VehiculoRepository;
import com.cootramixtol.Service.PlanillaService;
import com.cootramixtol.Util.ConsecutivoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlanillaServiceImpl implements PlanillaService {

    private final PlanillaRepository planillaRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ConductorRepository conductorRepository;
    private final ConsecutivoUtil consecutivoUtil;

    @Autowired
    public PlanillaServiceImpl(PlanillaRepository planillaRepository,
                               VehiculoRepository vehiculoRepository,
                               ConductorRepository conductorRepository,
                               ConsecutivoUtil consecutivoUtil) {
        this.planillaRepository = planillaRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.conductorRepository = conductorRepository;
        this.consecutivoUtil = consecutivoUtil;
    }

    @Override
    @Transactional
    public PlanillaResponse crear(PlanillaRequest request, String registradoPor) {
        Planilla planilla = generarPlanilla(
                request.getVehiculoPlaca().toUpperCase(),
                request.getFecha(),
                request.getTipoPlanilla(),
                registradoPor
        );
        planillaRepository.save(planilla);
        return toResponse(planilla);
    }

    @Override
    @Transactional
    public List<PlanillaResponse> crearMasiva(PlanillaMasivaRequest request, String registradoPor) {
        List<PlanillaResponse> resultado = new ArrayList<>();
        for (String placa : request.getPlacas()) {
            Planilla planilla = generarPlanilla(
                    placa.toUpperCase(),
                    request.getFecha(),
                    request.getTipoPlanilla(),
                    registradoPor
            );
            planillaRepository.save(planilla);
            resultado.add(toResponse(planilla));
        }
        return resultado;
    }

    private Planilla generarPlanilla(String placa, LocalDate fecha,
                                     com.cootramixtol.Enums.TipoPlanilla tipo,
                                     String registradoPor) {
        Vehiculo vehiculo = vehiculoRepository.findByPlaca(placa)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehículo no encontrado con placa: " + placa));

        if (!vehiculo.getActivo()) {
            throw new BusinessException(
                    "El vehículo " + placa + " está inactivo", HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if (vehiculo.getVigenciaSoat().isBefore(LocalDate.now())) {
            throw new BusinessException(
                    "El SOAT del vehículo " + placa + " está vencido",
                    HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if (vehiculo.getVigenciaRtm().isBefore(LocalDate.now())) {
            throw new BusinessException(
                    "La RTM del vehículo " + placa + " está vencida",
                    HttpStatus.UNPROCESSABLE_ENTITY);
        }

        Conductor conductor = conductorRepository
                .findByIdentificacion(vehiculo.getConductorId())
                .orElseThrow(() -> new BusinessException(
                        "El conductor del vehículo " + placa + " no existe",
                        HttpStatus.UNPROCESSABLE_ENTITY));

        if (!conductor.getActivo()) {
            throw new BusinessException(
                    "El conductor del vehículo " + placa + " está inactivo",
                    HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if (conductor.getVigenciaLicencia().isBefore(LocalDate.now())) {
            throw new BusinessException(
                    "La licencia del conductor del vehículo " + placa + " está vencida",
                    HttpStatus.UNPROCESSABLE_ENTITY);
        }

        Planilla planilla = new Planilla();
        planilla.setNumero(consecutivoUtil.siguienteValor("planillas"));
        planilla.setFecha(fecha);
        planilla.setHora(LocalTime.now());
        planilla.setConductorId(conductor.getIdentificacion());
        planilla.setVehiculoPlaca(placa);
        planilla.setTarifaId(vehiculo.getTarifaId());
        planilla.setTipoPlanilla(tipo);
        planilla.setEstado(EstadoPlanilla.ACTIVA);
        planilla.setRegistradoPor(registradoPor);
        planilla.setFechaRegistro(LocalDateTime.now());
        planilla.setUltimaActualizacion(LocalDateTime.now());
        return planilla;
    }

    @Override
    public PlanillaResponse buscarPorNumero(Long numero) {
        return planillaRepository.findByNumero(numero)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Planilla no encontrada con número: " + numero));
    }

    @Override
    public List<PlanillaResponse> filtrar(LocalDate fecha, String vehiculoPlaca, String estado) {
        return planillaRepository.findByFiltros(fecha, vehiculoPlaca, estado)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PlanillaResponse actualizar(Long numero, String conductorId,
                                       Long tarifaId, String estado) {
        Planilla planilla = planillaRepository.findByNumero(numero)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Planilla no encontrada con número: " + numero));

        if (conductorId != null) {
            if (!conductorRepository.existsByIdentificacion(conductorId)) {
                throw new BusinessException("El conductor no existe", HttpStatus.BAD_REQUEST);
            }
            planilla.setConductorId(conductorId);
        }
        if (tarifaId != null) {
            planilla.setTarifaId(tarifaId);
        }
        if (estado != null) {
            try {
                planilla.setEstado(EstadoPlanilla.valueOf(estado.toUpperCase()));
            } catch (IllegalArgumentException e) {
                throw new BusinessException("Estado de planilla inválido", HttpStatus.BAD_REQUEST);
            }
        }
        planilla.setUltimaActualizacion(LocalDateTime.now());
        planillaRepository.update(planilla);
        return toResponse(planilla);
    }

    private PlanillaResponse toResponse(Planilla p) {
        PlanillaResponse r = new PlanillaResponse();
        r.setNumero(p.getNumero());
        r.setFecha(p.getFecha());
        r.setHora(p.getHora());
        r.setConductorId(p.getConductorId());
        r.setVehiculoPlaca(p.getVehiculoPlaca());
        r.setTarifaId(p.getTarifaId());
        r.setTipoPlanilla(p.getTipoPlanilla());
        r.setEstado(p.getEstado());
        r.setRegistradoPor(p.getRegistradoPor());
        r.setFechaRegistro(p.getFechaRegistro());
        r.setUltimaActualizacion(p.getUltimaActualizacion());
        return r;
    }
}