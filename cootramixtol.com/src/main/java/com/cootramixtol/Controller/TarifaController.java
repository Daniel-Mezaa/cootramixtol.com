package com.cootramixtol.Controller;

import com.cootramixtol.Dtos.request.TarifaRequest;
import com.cootramixtol.Dtos.response.TarifaResponse;
import com.cootramixtol.Service.TarifaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarifas")
public class TarifaController {

    private final TarifaService tarifaService;

    @Autowired
    public TarifaController(TarifaService tarifaService) {
        this.tarifaService = tarifaService;
    }

    @PostMapping
    public ResponseEntity<TarifaResponse> crear(
            @Valid @RequestBody TarifaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(tarifaService.crear(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarifaResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(tarifaService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<TarifaResponse>> listar() {
        return ResponseEntity.ok(tarifaService.listar());
    }

    @PatchMapping("/{id}/inactivar")
    public ResponseEntity<TarifaResponse> inactivar(@PathVariable Long id) {
        return ResponseEntity.ok(tarifaService.inactivar(id));
    }
}