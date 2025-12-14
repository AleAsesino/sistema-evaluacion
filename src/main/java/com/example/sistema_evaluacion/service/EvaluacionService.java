package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.EvaluacionInfoDTO;
import com.example.sistema_evaluacion.dto.EvaluacionModificarDTO;
import com.example.sistema_evaluacion.dto.EvaluacionRegistroDTO;
import com.example.sistema_evaluacion.model.EvaluacionEntidad;

import java.util.List;

public interface EvaluacionService {
    List<EvaluacionInfoDTO> evaluaciones(Long idDocente);
    EvaluacionInfoDTO registrarEvalucion(Long idDocente, EvaluacionRegistroDTO dto);
    void eliminarEvaluacion(Long idEvaluacion);
    EvaluacionInfoDTO modificarEvaluacion(EvaluacionModificarDTO dto);
    void abrirSalaEvaluacion(Long idEvaluacion);
    void evaluacionIniciada(Long idEvaluacion);
    void evaluacionFinalizada(Long idEvaluacion);
}
