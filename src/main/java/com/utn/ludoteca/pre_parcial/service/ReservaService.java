package com.utn.ludoteca.pre_parcial.service;

import com.utn.ludoteca.pre_parcial.dto.request.ReservaRequestDTO;
import com.utn.ludoteca.pre_parcial.dto.response.ReservaResponseDTO;
import com.utn.ludoteca.pre_parcial.mapper.ReservaMapper;
import com.utn.ludoteca.pre_parcial.model.EstadoReserva;
import com.utn.ludoteca.pre_parcial.model.Reserva;
import com.utn.ludoteca.pre_parcial.model.Socio;
import com.utn.ludoteca.pre_parcial.repository.ReservaRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@NoArgsConstructor
@RequiredArgsConstructor
public class ReservaService {

    public ReservaRepository reservaRepository;
    public ReservaMapper reservaMapper;

    public ReservaResponseDTO createReserva(ReservaRequestDTO reservaRequest){

        Reserva reserva = reservaMapper.toEntity(reservaRequest);

        Reserva reservaGuardada = reservaRepository.save(reserva);

        return reservaMapper.toDto(reservaGuardada);

    }

    public List<ReservaResponseDTO> reservas() {
        List<Reserva> reservasEncontradas = reservaRepository.findAll();
        return reservasEncontradas
                .stream()
                .map(reservaMapper::toDto)
                .toList();
    }

    public List<ReservaResponseDTO> reservasByEstado(EstadoReserva estado){
        List<Reserva> reservas = reservaRepository.findByEstado(estado);
        return reservas
                .stream()
                .map(reservaMapper::toDto)
                .toList();
    }

    public List<ReservaResponseDTO> reservasBySocioId(Long socioId){
        List<Reserva> reservas = reservaRepository.findBySocioId(socioId);
        return reservas
                .stream()
                .map(reservaMapper::toDto)
                .toList();
    }

    public ReservaResponseDTO cancelarReserva(Long reservaId) {
        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow();
        reserva.setEstado(EstadoReserva.CANCELADA);
        return reservaMapper.toDto(reserva);
    }
}
