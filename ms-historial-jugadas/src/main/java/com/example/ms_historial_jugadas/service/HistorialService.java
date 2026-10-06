package com.example.ms_historial_jugadas.service;

import com.example.ms_historial_jugadas.model.Jugada;
import com.example.ms_historial_jugadas.repository.JugadaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HistorialService {

    private final JugadaRepository jugadaRepository;

    public HistorialService(JugadaRepository jugadaRepository) {
        this.jugadaRepository = jugadaRepository;
    }

    public Jugada registrarJugada(Long jugadorId,
                                  Integer valorDado,
                                  Integer posicionAnterior,
                                  Integer posicionNueva) {

        Jugada jugada = new Jugada();

        jugada.setJugadorId(jugadorId);
        jugada.setValorDado(valorDado);
        jugada.setPosicionAnterior(posicionAnterior);
        jugada.setPosicionNueva(posicionNueva);
        jugada.setFecha(LocalDateTime.now());

        return jugadaRepository.save(jugada);
    }

    public List<Jugada> listarJugadas() {
        return jugadaRepository.findAll();
    }

    public List<Jugada> listarJugadasJugador(Long jugadorId) {
        return jugadaRepository.findByJugadorId(jugadorId);
    }

    public Jugada buscarPorId(Long id) {
        return jugadaRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        jugadaRepository.deleteById(id);
    }
}