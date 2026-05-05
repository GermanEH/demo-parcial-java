package com.utn.ludoteca.pre_parcial.service;

import com.utn.ludoteca.pre_parcial.dto.request.JuegoRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.JuegoResponseDTO;
import com.utn.ludoteca.pre_parcial.mapper.JuegoMapper;
import com.utn.ludoteca.pre_parcial.model.Juego;
import com.utn.ludoteca.pre_parcial.repository.JuegoRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@NoArgsConstructor
@RequiredArgsConstructor
public class JuegoService {

    public JuegoRepository juegoRepository;
    public JuegoMapper juegoMapper;

    public JuegoResponseDTO createJuego(JuegoRequestDTO juegoRequest) {

        Juego juego = juegoMapper.toEntity(juegoRequest);

        Juego juegoGuardado = juegoRepository.save(juego);

        return juegoMapper.toDto(juegoGuardado);

    }

    public List<JuegoResponseDTO> listarJuegos(Boolean activo) {

        List<Juego> juegos = activo != null
                ? juegoRepository.findAllByActivo(activo)
                : juegoRepository.findAll();

        return juegos
                .stream()
                .map(juegoMapper::toDto)
                .toList();

    }

    public JuegoResponseDTO buscarJuego(Long juegoId) {
        Juego juegoEncontrado = juegoRepository.findById(juegoId)
                .orElseThrow(() -> new JuegoNoEncontradoException());

        return juegoMapper.toDto(juegoEncontrado);
    }


}
