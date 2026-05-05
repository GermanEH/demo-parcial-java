package com.utn.ludoteca.pre_parcial.dto.response;

import com.utn.ludoteca.pre_parcial.model.Reserva;
import com.utn.ludoteca.pre_parcial.model.Socio;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

import java.util.Date;
import java.util.List;

public class SocioResponseDTO {
    private Long id;
    private String nombre;
    private String email;
    private String dni;
    private Date fecha_alta;
    private boolean activo;
    private List<ReservaResponseDTO> reservas;
}
