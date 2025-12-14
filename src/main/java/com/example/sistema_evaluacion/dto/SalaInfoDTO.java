package com.example.sistema_evaluacion.dto;

import java.util.List;

public record SalaInfoDTO(
        String anfitrion,
        String nombreEvaluacion,
        String EstadoSala,
        List<EvaluacionEstInfoDTO> evaluacionesEst
) {
}
