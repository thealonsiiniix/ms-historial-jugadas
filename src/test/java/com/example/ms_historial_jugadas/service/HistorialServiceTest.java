package com.example.ms_historial_jugadas.service;

import com.example.ms_historial_jugadas.model.Jugada;
import com.example.ms_historial_jugadas.repository.JugadaRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HistorialServiceTest {

    private final JugadaRepository repo = mock(JugadaRepository.class);
    private final HistorialService service = new HistorialService(repo);

    @Test
    void registrarJugadaGuardaTodosLosDatosYLaFecha() {
        when(repo.save(any(Jugada.class))).thenAnswer(inv -> inv.getArgument(0));

        Jugada j = service.registrarJugada(3L, 4, 6, 10);

        assertEquals(3L, j.getJugadorId());
        assertEquals(4, j.getValorDado());
        assertEquals(6, j.getPosicionAnterior());
        assertEquals(10, j.getPosicionNueva());
        assertNotNull(j.getFecha());
    }

    @Test
    void buscarPorIdInexistenteDevuelveNull() {
        when(repo.findById(99L)).thenReturn(java.util.Optional.empty());

        assertNull(service.buscarPorId(99L));
    }
}
