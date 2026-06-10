package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.DespachoRequest;
import com.cootramixtol.Dtos.response.DespachoResponse;
import com.cootramixtol.Entity.Despacho;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Repository.DespachoRepository;
import com.cootramixtol.Repository.VehiculoRepository;
import com.cootramixtol.Service.DespachoService;
import com.cootramixtol.Util.ConsecutivoUtil;
import com.cootramixtol.Util.SanitizerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DespachoServiceImpl implements DespachoService {

    private final DespachoRepository despachoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ConsecutivoUtil consecutivoUtil;
    private final SanitizerUtil sanitizerUtil;

    @Autowired
    public DespachoServiceImpl(DespachoRepository despachoRepository,
                               VehiculoRepository vehiculoRepository,
                               ConsecutivoUtil consecutivoUtil,
                               SanitizerUtil sanitizerUtil) {
        this.despachoRepository = despachoRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.consecutivoUtil = consecutivoUtil;
        this.sanitizerUtil = sanitizerUtil;
    }

    @Override
    @Transactional
    public DespachoResponse crear(DespachoRequest request) {
        String placa = request.getVehiculoPlaca().toUpperCase();

        if (!vehiculoRepository.existsByPlaca(placa)) {
            throw new BusinessException("El vehículo no existe", HttpStatus.BAD_REQUEST);
        }

        Despacho despacho = new Despacho();
        despacho.setId(consecutivoUtil.siguienteValor("despachos"));
        despacho.setRuta(sanitizerUtil.sanitizarTexto(request.getRuta()));
        despacho.setVehiculoPlaca(placa);
        despacho.setHora(request.getHora());
        despacho.setFecha(request.getFecha());
        despacho.setNumeroPasajeros(request.getNumeroPasajeros());
        despacho.setFechaRegistro(LocalDateTime.now());

        despachoRepository.save(despacho);
        return toResponse(despacho);
    }

    @Override
    public List<DespachoResponse> filtrar(LocalDate fecha, String vehiculoPlaca, String ruta) {
        return despachoRepository.findByFiltros(fecha, vehiculoPlaca, ruta)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    private DespachoResponse toResponse(Despacho d) {
        DespachoResponse r = new DespachoResponse();
        r.setId(d.getId());
        r.setRuta(d.getRuta());
        r.setVehiculoPlaca(d.getVehiculoPlaca());
        r.setHora(d.getHora());
        r.setFecha(d.getFecha());
        r.setNumeroPasajeros(d.getNumeroPasajeros());
        r.setFechaRegistro(d.getFechaRegistro());
        return r;
    }
}