package com.cootramixtol.Controller;

import com.cootramixtol.Dtos.request.VehiculoRequest;
import com.cootramixtol.Dtos.response.VehiculoResponse;
import com.cootramixtol.Service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private final VehiculoService vehiculoService;

    @Autowired
    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }

    @PostMapping
    public ResponseEntity<VehiculoResponse> crear(
            @Valid @RequestBody VehiculoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculoService.crear(request));
    }

    @GetMapping("/{placa}")
    public ResponseEntity<VehiculoResponse> buscar(
            @PathVariable String placa) {
        return ResponseEntity.ok(vehiculoService.buscarPorPlaca(placa));
    }

    @GetMapping
    public ResponseEntity<List<VehiculoResponse>> filtrar(
            @RequestParam(required = false) String placa,
            @RequestParam(required = false) String tipo) {
        return ResponseEntity.ok(vehiculoService.filtrar(placa, tipo));
    }

    @PutMapping("/{placa}")
    public ResponseEntity<VehiculoResponse> actualizar(
            @PathVariable String placa,
            @Valid @RequestBody VehiculoRequest request) {
        return ResponseEntity.ok(vehiculoService.actualizar(placa, request));
    }
}