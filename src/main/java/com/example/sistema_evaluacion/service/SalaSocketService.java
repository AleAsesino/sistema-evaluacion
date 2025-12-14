package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.EvaluacionEstRegistroDTO;

public interface SalaSocketService {
    void agregarUsuario(String codigo, String sessionId, EvaluacionEstRegistroDTO dto);
    void retirarUsuario(Long idEvaluacionEst);
}
