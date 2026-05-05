package com.utn.ludoteca.pre_parcial.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Socio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String email;
    private String dni;
    private Date fecha_alta;
    private boolean activo;

    //bidirec. porque me interesa listar las reservas del socio
    @OneToMany(mappedBy = "socio")
    private List<Reserva> reservas = new ArrayList<>();

}
