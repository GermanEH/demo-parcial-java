package com.utn.ludoteca.pre_parcial.dto.request;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;
import java.util.Date;

public class SocioRequestDTO {
    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;
    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "Debe tener formato de email")
    private String email;

    @NotBlank(message = "El dni no puede estar vacío")
    @Length(min=7,max=8, message = "El dni debe tener entre 7 y 8 caracteres")
    private String dni;

    @FutureOrPresent(message = "La fecha no puede ser en el pasado")
    private Date fecha_alta;

    private boolean activo = false;

}
