package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.dto.OpcionDTO;
import com.example.sistema_evaluacion.dto.OpcionRegistroDTO;
import com.example.sistema_evaluacion.model.OpcionEntidad;
import com.example.sistema_evaluacion.model.PreguntaEntidad;
import com.example.sistema_evaluacion.repository.OpcionRepository;
import com.example.sistema_evaluacion.service.OpcionService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OpcionServiceImpl implements OpcionService {
    private final OpcionRepository opcionRepository;

    public OpcionServiceImpl(OpcionRepository opcionRepository) {
        this.opcionRepository = opcionRepository;
    }

    @Override
    public List<OpcionEntidad> opcionesDelBanco(Long idBanco) {
        return opcionRepository.findByPregunta_Banco_IdBanco(idBanco);
    }

    @Override
    public void registrarOpcion(List<OpcionRegistroDTO> dtos, Long idPregunta) {
        List<OpcionEntidad> opciones = new ArrayList<>();
        for(OpcionRegistroDTO dto:dtos){
            OpcionEntidad opcionEntidad = new OpcionEntidad();
            opcionEntidad.setEnunciado(dto.enunciado());
            opcionEntidad.setInciso(dto.inciso());

            PreguntaEntidad preguntaEntidad = new PreguntaEntidad();
            preguntaEntidad.setIdPregunta(idPregunta);
            opcionEntidad.setPregunta(preguntaEntidad);
            opciones.add(opcionEntidad);
        }
        opcionRepository.saveAll(opciones);
    }
}
