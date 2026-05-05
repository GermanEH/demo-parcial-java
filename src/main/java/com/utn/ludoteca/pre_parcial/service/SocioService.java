package com.utn.ludoteca.pre_parcial.service;
import com.utn.ludoteca.pre_parcial.dto.request.SocioRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.SocioResponseDTO;
import com.utn.ludoteca.pre_parcial.mapper.SocioMapper;
import com.utn.ludoteca.pre_parcial.model.Socio;
import com.utn.ludoteca.pre_parcial.repository.SocioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SocioService {

    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    public SocioResponseDTO createSocio(SocioRequestDTO socioRequest){

        Socio socio = socioMapper.toEntity(socioRequest);

        Socio socioGuardado = socioRepository.save(socio);

        return socioMapper.toDto(socioGuardado);

    }

    public List<SocioResponseDTO> listSocios() {
        List<Socio> sociosEncontrados = socioRepository.findAll();
        return sociosEncontrados
                .stream()
                .map(socioMapper::toDto)
                .toList();
    }

    public SocioResponseDTO findSocio(Long socioId) {
        Socio socioEncontrado = socioRepository.findById(socioId)
                .orElseThrow(() -> new SocioNoEncontradoException("ID no existe"));
        return socioMapper.toDto(socioEncontrado);
    }

}
