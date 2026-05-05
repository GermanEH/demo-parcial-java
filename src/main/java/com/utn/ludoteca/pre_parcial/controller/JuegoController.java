package com.utn.ludoteca.pre_parcial.controller;

import com.utn.ludoteca.pre_parcial.dto.request.JuegoRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.JuegoResponseDTO;
import com.utn.ludoteca.pre_parcial.service.JuegoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JuegoController {

    JuegoService juegoService;
    @PostMapping("/api/juegos")
    public ResponseEntity<JuegoResponseDTO> crearJuego(@Valid @RequestBody JuegoRequestDTO juegoRequest){
        JuegoResponseDTO nuevoJuego = juegoService.createJuego(juegoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoJuego);
    }

    @GetMapping("/api/juegos")
    //mejor usar wrapper Boolean por el null
    public ResponseEntity<List<JuegoResponseDTO>> listarJuegos(@RequestParam(required = false) Boolean activo){
        List<JuegoResponseDTO> juegos = juegoService.listarJuegos(activo);

        return ResponseEntity.ok(juegos);
    }

    @GetMapping("/api/juegos")
    public ResponseEntity<JuegoResponseDTO> buscarJuego(@PathVariable Long juegoId) {
        JuegoResponseDTO juego = juegoService.buscarJuego(juegoId);
        return ResponseEntity.ok(juego);
    }


}
