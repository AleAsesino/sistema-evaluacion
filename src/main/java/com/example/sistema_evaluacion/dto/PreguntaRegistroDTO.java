package com.example.sistema_evaluacion.dto;

import java.util.List;

public record PreguntaRegistroDTO(
        String enunciado,
        String opcionCorrecta,
        List<OpcionRegistroDTO> opciones
) {
}
