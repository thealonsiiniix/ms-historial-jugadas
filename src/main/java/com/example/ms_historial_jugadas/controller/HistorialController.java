package com.example.ms_historial_jugadas.controller;

import com.example.ms_historial_jugadas.dto.JugadaRequest;
import com.example.ms_historial_jugadas.model.Jugada;
import com.example.ms_historial_jugadas.service.HistorialService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/historial")
public class HistorialController {

    private final HistorialService historialService;

    public HistorialController(HistorialService historialService) {
        this.historialService = historialService;
    }

    @PostMapping
    public ResponseEntity<Jugada> registrarJugada(@Valid @RequestBody JugadaRequest request) {

        Jugada jugada = historialService.registrarJugada(
                request.jugadorId(),
                request.valorDado(),
                request.posicionAnterior(),
                request.posicionNueva()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(jugada);
    }

    @GetMapping
    public ResponseEntity<List<Jugada>> listarJugadas() {
        return ResponseEntity.ok(historialService.listarJugadas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jugada> buscarPorId(@PathVariable Long id) {

        Jugada jugada = historialService.buscarPorId(id);

        if (jugada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(jugada);
    }

    @GetMapping("/jugador/{jugadorId}")
    public ResponseEntity<List<Jugada>> listarJugadasJugador(@PathVariable Long jugadorId) {

        return ResponseEntity.ok(historialService.listarJugadasJugador(jugadorId));
    }
}
