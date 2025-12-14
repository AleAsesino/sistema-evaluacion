package com.example.sistema_evaluacion.dto;

import java.time.LocalDateTime;

public record MessageStateDTO(
        String mensaje,
        LocalDateTime fecha
) {
}
