package com.utn.ludoteca.pre_parcial.dto.request;
import com.utn.ludoteca.pre_parcial.model.EstadoReserva;
import com.utn.ludoteca.pre_parcial.model.Juego;
import com.utn.ludoteca.pre_parcial.model.Socio;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.Date;

public class ReservaRequestDTO {

    @FutureOrPresent(message = "La fecha no puede ser en el pasado")
    private Date fecha_reserva;
    @FutureOrPresent(message = "La fecha no puede ser en el pasado")
    private Date fecha_retiro;
    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidad;

    @NotBlank
    @Pattern(regexp = "CONFIRMADA|CANCELADA", message = "El estado debe ser CONFIRMADA o CANCELADA")
    private EstadoReserva estado;

    //mandar los ids solo
    //@NotNull(message = "El socio es requerido")
    //private Socio socio;
    //@NotNull(message = "El juego es requerido")
    //private Juego juego;

}
