package com.cootramixtol.Controller;

import com.cootramixtol.Dtos.request.AfiliacionRequest;
import com.cootramixtol.Dtos.response.AfiliacionResponse;
import com.cootramixtol.Service.AfiliacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/afiliaciones")
public class AfiliacionController {

    private final AfiliacionService afiliacionService;

    @Autowired
    public AfiliacionController(AfiliacionService afiliacionService) {
        this.afiliacionService = afiliacionService;
    }

    @PostMapping
    public ResponseEntity<AfiliacionResponse> crear(
            @Valid @RequestBody AfiliacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(afiliacionService.crear(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AfiliacionResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(afiliacionService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<AfiliacionResponse>> filtrar(
            @RequestParam(required = false) String asociadoId,
            @RequestParam(required = false) String vehiculoPlaca) {
        return ResponseEntity.ok(afiliacionService.filtrar(asociadoId, vehiculoPlaca));
    }

    @PatchMapping("/{id}/desafiliar")
    public ResponseEntity<AfiliacionResponse> desafiliar(@PathVariable Long id) {
        return ResponseEntity.ok(afiliacionService.desafiliar(id));
    }
}