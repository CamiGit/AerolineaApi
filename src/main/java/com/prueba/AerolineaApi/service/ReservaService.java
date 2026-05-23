package com.prueba.AerolineaApi.service;

import com.prueba.AerolineaApi.DTO.ReservaRequestDTO;
import com.prueba.AerolineaApi.DTO.ReservaResponseDTO;
import com.prueba.AerolineaApi.model.Pasajero;
import com.prueba.AerolineaApi.model.Reserva;
import com.prueba.AerolineaApi.model.Vuelo;
import com.prueba.AerolineaApi.repository.PasajeroRepository;
import com.prueba.AerolineaApi.repository.ReservaRepository;
import com.prueba.AerolineaApi.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    public ReservaService(ReservaRepository reservaRepository,
                          PasajeroRepository pasajeroRepository,
                          VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public List<ReservaResponseDTO> findAll(){
        return reservaRepository.findAll()
                .stream()
                .map(ReservaResponseDTO::desde)
                .collect(Collectors.toList());
    }

    public ReservaResponseDTO findById(Long id){
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null)return null;
        return ReservaResponseDTO.desde(reserva);
    }

    public ReservaResponseDTO save(ReservaRequestDTO dto){
        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);
        Reserva item = new Reserva(dto.getFechaReserva(), dto.getClase(), pasajero, vuelo);
        return ReservaResponseDTO.desde(reservaRepository.save(item));
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto){
        Reserva existente = reservaRepository.findById(id).orElse(null);
        if (existente == null) return null;

        Optional<Pasajero> pasajero = pasajeroRepository.findById(dto.getPasajeroId());
        if (pasajero.isEmpty()) return null;

        Optional<Vuelo> vuelo = vueloRepository.findById(dto.getVueloId());
        if (vuelo.isEmpty()) return null;

        existente.setFechaReserva(dto.getFechaReserva());
        existente.setClase(dto.getClase());
        existente.setPasajero(pasajero.get());
        existente.setVuelo(vuelo.get());

        Reserva actualizada = reservaRepository.save(existente);
        return ReservaResponseDTO.desde(actualizada);
    }

    public void delete(Long id){
        reservaRepository.deleteById(id);
    }
}
