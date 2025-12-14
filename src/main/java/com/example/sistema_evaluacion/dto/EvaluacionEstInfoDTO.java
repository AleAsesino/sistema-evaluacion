package com.example.sistema_evaluacion.dto;

public record EvaluacionEstInfoDTO(
    Long idEvaluacionEst,
    Integer ci,
    String nombres,
    String apellidoPaterno,
    String apellidoMaterno,
    Double nota
) {
}
