package com.utn.ludoteca.pre_parcial.controller;

import com.utn.ludoteca.pre_parcial.dto.request.SocioRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.SocioResponseDTO;
import com.utn.ludoteca.pre_parcial.model.Socio;
import com.utn.ludoteca.pre_parcial.service.SocioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SocioController {

    SocioService socioService;

    @PostMapping("/api/socios")
    public ResponseEntity<SocioResponseDTO> crearSocio(@Valid @RequestBody SocioRequestDTO socioRequest) {
        SocioResponseDTO nuevoSocio = socioService.createSocio(socioRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoSocio);
    }

    @GetMapping("/api/socios")
    public ResponseEntity<List<SocioResponseDTO>> listarSocios() {
        List<SocioResponseDTO> socios = socioService.listSocios();
        return ResponseEntity.ok().body(socios);
    }
    @GetMapping("/api/socios")
    public ResponseEntity<SocioResponseDTO> buscarSocio(@PathVariable Long socioId){
        SocioResponseDTO socio = socioService.findSocio(socioId);
        return ResponseEntity.ok(socio);
    }

}
