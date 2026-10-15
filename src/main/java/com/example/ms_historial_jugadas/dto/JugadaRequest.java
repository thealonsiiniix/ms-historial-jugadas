package com.example.ms_historial_jugadas.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record JugadaRequest(
        @NotNull(message = "jugadorId es obligatorio") Long jugadorId,
        @NotNull(message = "valorDado es obligatorio")
        @Min(value = 1, message = "valorDado debe ser al menos 1")
        @Max(value = 6, message = "valorDado no puede ser mayor que 6") Integer valorDado,
        @NotNull(message = "posicionAnterior es obligatoria")
        @Min(value = 0, message = "posicionAnterior no puede ser negativa") Integer posicionAnterior,
        @NotNull(message = "posicionNueva es obligatoria")
        @Min(value = 0, message = "posicionNueva no puede ser negativa") Integer posicionNueva) {
}
