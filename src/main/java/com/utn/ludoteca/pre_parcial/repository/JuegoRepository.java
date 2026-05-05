package com.utn.ludoteca.pre_parcial.repository;

import com.utn.ludoteca.pre_parcial.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JuegoRepository extends JpaRepository<Juego, Long> {

    List<Juego> findAllByActivo(Boolean activo);
}
