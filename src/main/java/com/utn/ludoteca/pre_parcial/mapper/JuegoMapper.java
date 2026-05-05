package com.utn.ludoteca.pre_parcial.mapper;
import com.utn.ludoteca.pre_parcial.dto.request.JuegoRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.JuegoResponseDTO;
import com.utn.ludoteca.pre_parcial.model.Juego;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface JuegoMapper {

    Juego toEntity(JuegoRequestDTO juego);

    JuegoResponseDTO toDto(Juego juego);

}
