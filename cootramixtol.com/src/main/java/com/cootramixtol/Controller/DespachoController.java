package com.cootramixtol.Controller;

import com.cootramixtol.Dtos.request.DespachoRequest;
import com.cootramixtol.Dtos.response.DespachoResponse;
import com.cootramixtol.Service.DespachoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/despachos")
public class DespachoController {

    private final DespachoService despachoService;

    @Autowired
    public DespachoController(DespachoService despachoService) {
        this.despachoService = despachoService;
    }

    @PostMapping
    public ResponseEntity<DespachoResponse> crear(
            @Valid @RequestBody DespachoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(despachoService.crear(request));
    }

    @GetMapping
    public ResponseEntity<List<DespachoResponse>> filtrar(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) String vehiculoPlaca,
            @RequestParam(required = false) String ruta) {
        return ResponseEntity.ok(despachoService.filtrar(fecha, vehiculoPlaca, ruta));
    }
}