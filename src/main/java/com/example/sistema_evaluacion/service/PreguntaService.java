package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.PreguntaInfoDTO;
import com.example.sistema_evaluacion.dto.PreguntaRegistroDTO;

import java.util.List;

public interface PreguntaService {
    List<PreguntaInfoDTO> preguntasBanco(Long idBanco);
    PreguntaInfoDTO registrarPregunta(PreguntaRegistroDTO dto, Long idBanco);
    void eliminarPregunta(Long idPregunta);

}