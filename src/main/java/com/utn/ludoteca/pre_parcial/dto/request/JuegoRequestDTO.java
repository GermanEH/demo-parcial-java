package com.utn.ludoteca.pre_parcial.dto.request;
import jakarta.validation.constraints.*;

public class JuegoRequestDTO {
        @NotBlank(message = "El nombre no puede estar vacío")
        @Size(min = 3, max = 20, message = "El nombre no puede tener menos de 3 carcteres ni más de 20")
        private String nombre;
        @NotBlank(message = "La categoria no puede estar vacío")
        @Size(min = 3, max = 20, message = "El nombre no puede tener menos de 3 carcteres ni más de 20")
        private String categoria;
        @NotNull(message = "La edad mínima es obligatoria")
        @Min(value = 13, message = "Debe indicar edad mínima, que al menos debe ser 13 años")
        private Integer edad_minima;

        @NotNull(message = "El stock es obligatorio")
        @Min(value = 1, message = "El stock no puede ser inferior a 1")
        @Max(value = 1000, message = "El sotck no puede ser superior a 1000")
        private Integer stock_disponible;

        private boolean activo = false;

}
