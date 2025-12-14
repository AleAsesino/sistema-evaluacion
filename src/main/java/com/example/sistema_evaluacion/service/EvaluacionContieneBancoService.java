package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.BancoInfoDTO;

import java.util.List;

public interface EvaluacionContieneBancoService {
    void EvaluacionAgregaBanco(Long idEvalucion, Long idBanco);
    void EvaluacionQuitaBanco(Long idEvaluacion, Long idBanco);
    List<BancoInfoDTO> EvaluacionMuestraBancos(Long idEvaluacion);
}
