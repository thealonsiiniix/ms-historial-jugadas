package com.example.ms_historial_jugadas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "jugadas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Jugada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long jugadorId;

    private Integer valorDado;

    private Integer posicionAnterior;

    private Integer posicionNueva;

    private LocalDateTime fecha;
}