package com.utn.ludoteca.pre_parcial.service;

import com.utn.ludoteca.pre_parcial.dto.request.JuegoRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.JuegoResponseDTO;
import com.utn.ludoteca.pre_parcial.mapper.JuegoMapper;
import com.utn.ludoteca.pre_parcial.model.Juego;
import com.utn.ludoteca.pre_parcial.repository.JuegoRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@NoArgsConstructor
@RequiredArgsConstructor
public class JuegoService {

    public JuegoRepository juegoRepository;
    public JuegoMapper juegoMapper;

    public JuegoResponseDTO createJuego(JuegoRequestDTO juegoRequest){

        Juego juego = juegoMapper.toEntity(juegoRequest);

        Juego juegoGuardado = juegoRepository.save(juego);

        return juegoMapper.toDto(juegoGuardado);

    }


}
