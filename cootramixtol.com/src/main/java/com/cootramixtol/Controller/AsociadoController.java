package com.cootramixtol.Controller;

import com.cootramixtol.Dtos.request.AsociadoRequest;
import com.cootramixtol.Dtos.response.AsociadoResponse;
import com.cootramixtol.Service.AsociadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asociados")
public class AsociadoController {

    private final AsociadoService asociadoService;

    @Autowired
    public AsociadoController(AsociadoService asociadoService) {
        this.asociadoService = asociadoService;
    }

    @PostMapping
    public ResponseEntity<AsociadoResponse> crear(
            @Valid @RequestBody AsociadoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(asociadoService.crear(request));
    }

    @GetMapping("/{identificacion}")
    public ResponseEntity<AsociadoResponse> buscar(
            @PathVariable String identificacion) {
        return ResponseEntity.ok(asociadoService.buscarPorIdentificacion(identificacion));
    }

    @GetMapping
    public ResponseEntity<List<AsociadoResponse>> filtrar(
            @RequestParam(required = false) String nombres,
            @RequestParam(required = false) Boolean activo) {
        return ResponseEntity.ok(asociadoService.filtrar(nombres, activo));
    }

    @PutMapping("/{identificacion}")
    public ResponseEntity<AsociadoResponse> actualizar(
            @PathVariable String identificacion,
            @Valid @RequestBody AsociadoRequest request) {
        return ResponseEntity.ok(asociadoService.actualizar(identificacion, request));
    }
}