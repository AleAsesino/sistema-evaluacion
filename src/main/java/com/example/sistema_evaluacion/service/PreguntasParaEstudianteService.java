package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.PreguntaInfoDTO;
import com.example.sistema_evaluacion.dto.RespuestaEvalucionDTO;

import java.util.List;

public interface PreguntasParaEstudianteService {
    List<PreguntaInfoDTO> preguntasAleatorias( Long idEvaluacion);
    Double guardarPreguntas(List<RespuestaEvalucionDTO> respuestas,Long idEvaluacionEst);
}
