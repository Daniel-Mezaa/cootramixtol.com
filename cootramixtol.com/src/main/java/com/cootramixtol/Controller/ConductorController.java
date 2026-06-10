package com.cootramixtol.Controller;

import com.cootramixtol.Dtos.request.ConductorRequest;
import com.cootramixtol.Dtos.response.ConductorResponse;
import com.cootramixtol.Service.ConductorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conductores")
public class ConductorController {

    private final ConductorService conductorService;

    @Autowired
    public ConductorController(ConductorService conductorService) {
        this.conductorService = conductorService;
    }

    @PostMapping
    public ResponseEntity<ConductorResponse> crear(
            @Valid @RequestBody ConductorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(conductorService.crear(request));
    }

    @GetMapping("/{identificacion}")
    public ResponseEntity<ConductorResponse> buscar(
            @PathVariable String identificacion) {
        return ResponseEntity.ok(conductorService.buscarPorIdentificacion(identificacion));
    }

    @GetMapping
    public ResponseEntity<List<ConductorResponse>> filtrar(
            @RequestParam(required = false) String nombres,
            @RequestParam(required = false) Boolean activo) {
        return ResponseEntity.ok(conductorService.filtrar(nombres, activo));
    }

    @PutMapping("/{identificacion}")
    public ResponseEntity<ConductorResponse> actualizar(
            @PathVariable String identificacion,
            @Valid @RequestBody ConductorRequest request) {
        return ResponseEntity.ok(conductorService.actualizar(identificacion, request));
    }
}