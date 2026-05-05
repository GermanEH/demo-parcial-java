package com.utn.ludoteca.pre_parcial.mapper;

import com.utn.ludoteca.pre_parcial.dto.request.SocioRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.SocioResponseDTO;
import com.utn.ludoteca.pre_parcial.model.Socio;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = { ReservaMapper.class })
public interface SocioMapper {

    Socio toEntity(SocioRequestDTO socio);
    SocioResponseDTO toDto(Socio socio);

}
