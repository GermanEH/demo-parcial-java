package com.utn.ludoteca.pre_parcial.controller;

import com.utn.ludoteca.pre_parcial.dto.request.ReservaRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.ReservaResponseDTO;
import com.utn.ludoteca.pre_parcial.model.EstadoReserva;
import com.utn.ludoteca.pre_parcial.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReservaController {

    ReservaService reservaService;

    @PostMapping("/api/reservas")
    public ResponseEntity<ReservaResponseDTO> crearReserva(@Valid @RequestBody ReservaRequestDTO reservaRequest) {
        ReservaResponseDTO nuevaReserva = reservaService.createReserva(reservaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaReserva);
    }

    @GetMapping("/api/reservas")
    public ResponseEntity<List<ReservaResponseDTO>> listarReservasOFiltrar(@RequestParam(required = false) EstadoReserva estado) {
        List<ReservaResponseDTO> reservas = reservaService.listarReservas(estado);
        return ResponseEntity.ok(reservas);
    }

    @GetMapping("/api/reservas")
    public ResponseEntity<List<ReservaResponseDTO>> buscarReservasPorSocioId(@RequestParam Long reservaId){
        List<ReservaResponseDTO> reservas = reservaService.buscarReservasBySocioId(reservaId);
        return ResponseEntity.ok(reservas);
    }

    @DeleteMapping("/api/reservas")
    public ResponseEntity<Void> cancelarReserva(@RequestParam Long reservaId){
        reservaService.cancelarReserva(reservaId);
        return ResponseEntity.noContent().build();
    }
}
