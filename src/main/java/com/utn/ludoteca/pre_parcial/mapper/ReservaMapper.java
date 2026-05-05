package com.utn.ludoteca.pre_parcial.mapper;
import com.utn.ludoteca.pre_parcial.dto.request.ReservaRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.ReservaResponseDTO;
import com.utn.ludoteca.pre_parcial.model.Reserva;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {SocioMapper.class, JuegoMapper.class})
public interface ReservaMapper  {

    Reserva toEntity(ReservaRequestDTO reserva);

    @Mapping(source = "socio.nombre", target = "nombre_socio")
    @Mapping(source = "juego.nombre", target = "nombre_juego")
    ReservaResponseDTO toDto(Reserva reserva);

}
