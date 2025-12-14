package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.OpcionDTO;
import com.example.sistema_evaluacion.dto.OpcionRegistroDTO;
import com.example.sistema_evaluacion.model.OpcionEntidad;

import java.util.List;

public interface OpcionService {
    List<OpcionEntidad> opcionesDelBanco(Long idBanco);
    void registrarOpcion(List<OpcionRegistroDTO> dtos,Long idPregunta);

}
