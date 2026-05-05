package com.utn.ludoteca.pre_parcial.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date fecha_reserva;

    private Date fecha_retiro;

    private Integer cantidad;

    @Enumerated(EnumType.STRING)
    private EstadoReserva estado;
    @ManyToOne
    @JoinColumn(name = "id_socio") //el que tiene el join es el que domina
    private Socio socio;
    @ManyToOne
    @JoinColumn(name = "id_juego")
    private Juego juego;

}
