package com.cootramixtol.Controller;

import com.cootramixtol.Dtos.request.PlanillaMasivaRequest;
import com.cootramixtol.Dtos.request.PlanillaRequest;
import com.cootramixtol.Dtos.response.PlanillaResponse;
import com.cootramixtol.Service.PlanillaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/planillas")
public class PlanillaController {

    private final PlanillaService planillaService;

    @Autowired
    public PlanillaController(PlanillaService planillaService) {
        this.planillaService = planillaService;
    }

    @PostMapping
    public ResponseEntity<PlanillaResponse> crear(
            @Valid @RequestBody PlanillaRequest request,
            Authentication authentication) {
        String registradoPor = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(planillaService.crear(request, registradoPor));
    }

    @PostMapping("/masiva")
    public ResponseEntity<List<PlanillaResponse>> crearMasiva(
            @Valid @RequestBody PlanillaMasivaRequest request,
            Authentication authentication) {
        String registradoPor = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(planillaService.crearMasiva(request, registradoPor));
    }

    @GetMapping("/{numero}")
    public ResponseEntity<PlanillaResponse> buscar(@PathVariable Long numero) {
        return ResponseEntity.ok(planillaService.buscarPorNumero(numero));
    }

    @GetMapping
    public ResponseEntity<List<PlanillaResponse>> filtrar(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) String vehiculoPlaca,
            @RequestParam(required = false) String estado) {
        return ResponseEntity.ok(planillaService.filtrar(fecha, vehiculoPlaca, estado));
    }

    @PatchMapping("/{numero}")
    public ResponseEntity<PlanillaResponse> actualizar(
            @PathVariable Long numero,
            @RequestBody Map<String, String> campos) {
        String conductorId = campos.get("conductorId");
        String tarifaIdStr = campos.get("tarifaId");
        String estado = campos.get("estado");
        Long tarifaId = tarifaIdStr != null ? Long.parseLong(tarifaIdStr) : null;
        return ResponseEntity.ok(
                planillaService.actualizar(numero, conductorId, tarifaId, estado));
    }
}