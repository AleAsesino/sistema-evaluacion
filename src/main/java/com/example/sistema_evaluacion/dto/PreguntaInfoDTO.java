package com.example.sistema_evaluacion.dto;

import java.util.List;

public record PreguntaInfoDTO(
        Long idPregunta,
        String enunciado,
        String OpcionCorrecta,
        List<OpcionDTO> opciones
) {
}
