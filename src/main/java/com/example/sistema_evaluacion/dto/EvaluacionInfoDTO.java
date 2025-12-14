package com.example.sistema_evaluacion.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record EvaluacionInfoDTO(
        Long idEvaluacion,
        String nombre,
        LocalDate fechaInicio,
        LocalTime horaInicio,
        LocalTime horaFinal,
        String estado,
        String codigo
) {
}
