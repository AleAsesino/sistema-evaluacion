package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.dto.OpcionDTO;
import com.example.sistema_evaluacion.dto.PreguntaInfoDTO;
import com.example.sistema_evaluacion.dto.PreguntaRegistroDTO;
import com.example.sistema_evaluacion.model.BancoEntidad;
import com.example.sistema_evaluacion.model.OpcionEntidad;
import com.example.sistema_evaluacion.model.PreguntaEntidad;
import com.example.sistema_evaluacion.repository.OpcionRepository;
import com.example.sistema_evaluacion.repository.PreguntaRepository;
import com.example.sistema_evaluacion.service.OpcionService;
import com.example.sistema_evaluacion.service.PreguntaService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PreguntaServiceImpl implements PreguntaService {
    private final PreguntaRepository preguntaRepository;
    private final OpcionService opcionService;
    private final OpcionRepository opcionRepository;

    public PreguntaServiceImpl(PreguntaRepository preguntaRepository, OpcionService opcionService, OpcionRepository opcionRepository) {
        this.preguntaRepository = preguntaRepository;
        this.opcionService = opcionService;
        this.opcionRepository = opcionRepository;
    }

    @Override
    public List<PreguntaInfoDTO> preguntasBanco(Long idBanco) {
        var preguntas = preguntaRepository.findPreguntasConOpciones(idBanco);
        return preguntas.stream().map(this::toDto).toList();
    }

    @Override
    public PreguntaInfoDTO registrarPregunta(PreguntaRegistroDTO dto, Long idBanco) {
        PreguntaEntidad preguntaEntidad = new PreguntaEntidad();
        preguntaEntidad.setEnunciado(dto.enunciado());
        preguntaEntidad.setOpcionCorrecta(dto.opcionCorrecta());

        BancoEntidad bancoEntidad = new BancoEntidad();
        bancoEntidad.setIdBanco(idBanco);

        preguntaEntidad.setBanco(bancoEntidad);

        var preguntaGuardado = preguntaRepository.save(preguntaEntidad);

        //ahora guardamos las opciones
        opcionService.registrarOpcion(dto.opciones(),preguntaGuardado.getIdPregunta());
        return toDto(preguntaGuardado);
    }

    @Override
    public void eliminarPregunta(Long idPregunta) {
        preguntaRepository.deleteById(idPregunta);
    }


    private PreguntaInfoDTO toDto(PreguntaEntidad preguntaEntidad){
        return new PreguntaInfoDTO(
                preguntaEntidad.getIdPregunta(),
                preguntaEntidad.getEnunciado(),
                preguntaEntidad.getOpcionCorrecta(),
                preguntaEntidad.getOpciones().stream().map(this::toDTOOpcion).toList()
        );
    }


    private OpcionDTO toDTOOpcion(OpcionEntidad opcionEntidad){
        return new OpcionDTO(
                opcionEntidad.getIdOpcion(),
                opcionEntidad.getEnunciado(),
                opcionEntidad.getInciso()
        );
    }
}
