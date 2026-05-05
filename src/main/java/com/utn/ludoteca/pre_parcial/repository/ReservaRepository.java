package com.utn.ludoteca.pre_parcial.repository;

import com.utn.ludoteca.pre_parcial.model.EstadoReserva;
import com.utn.ludoteca.pre_parcial.model.Reserva;
import com.utn.ludoteca.pre_parcial.model.Socio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByEstado(EstadoReserva estado);

    List<Reserva> findBySocioId(Long socio_id);

}
