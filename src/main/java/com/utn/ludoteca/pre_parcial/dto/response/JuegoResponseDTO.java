package com.utn.ludoteca.pre_parcial.dto.response;

import jakarta.validation.constraints.*;
import org.mapstruct.Mapper;

public class JuegoResponseDTO {
    private Long id;
    private String nombre;
    private String categoria;
    private Integer edad_minima;
    private Integer stock_disponible;
    private boolean activo = false;
}
