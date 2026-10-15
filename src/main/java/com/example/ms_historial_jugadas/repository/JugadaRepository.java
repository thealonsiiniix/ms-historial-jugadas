package com.example.ms_historial_jugadas.repository;

import com.example.ms_historial_jugadas.model.Jugada;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JugadaRepository extends JpaRepository<Jugada, Long> {

    List<Jugada> findAllByOrderByIdAsc();

    List<Jugada> findByJugadorIdOrderByIdAsc(Long jugadorId);
}
