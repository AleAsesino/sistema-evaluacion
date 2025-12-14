package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.EvaluacionEstInfoDTO;
import com.example.sistema_evaluacion.dto.EvaluacionEstRegistroDTO;
import com.example.sistema_evaluacion.dto.EvaluacionInfoEstudianteDTO;

import java.util.List;

public interface EvaluacionEstService {
    EvaluacionInfoEstudianteDTO estudianteEntraEvaluacion(String codigo);
    List<EvaluacionEstInfoDTO> mostrarEvaluacionesEst(Long idEvaluacion);
    EvaluacionEstInfoDTO registrarEvaluacionEst(EvaluacionEstRegistroDTO dto);
}
