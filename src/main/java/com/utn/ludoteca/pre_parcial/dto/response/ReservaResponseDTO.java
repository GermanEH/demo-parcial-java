package com.utn.ludoteca.pre_parcial.dto.response;

import com.utn.ludoteca.pre_parcial.model.EstadoReserva;
import com.utn.ludoteca.pre_parcial.model.Juego;
import com.utn.ludoteca.pre_parcial.model.Socio;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.Date;

public class ReservaResponseDTO {
    private Long id;
    private Date fecha_reserva;
    private Date fecha_retiro;
    private Integer cantidad;
    private EstadoReserva estado;

    //puede ser sólo el nombre
    private String nombre_socio;

    //puede ser sólo el nombre
    private String nombre_juego;

}
