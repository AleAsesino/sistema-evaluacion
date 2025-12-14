package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.dto.OpcionDTO;
import com.example.sistema_evaluacion.dto.PreguntaInfoDTO;
import com.example.sistema_evaluacion.dto.RespuestaEvalucionDTO;
import com.example.sistema_evaluacion.exception.RecursoNoEncontradoException;
import com.example.sistema_evaluacion.model.EvaluacionEntidad;
import com.example.sistema_evaluacion.model.EvaluacionEstEntidad;
import com.example.sistema_evaluacion.model.OpcionEntidad;
import com.example.sistema_evaluacion.model.PreguntaEntidad;
import com.example.sistema_evaluacion.repository.EvaluacionEstRepository;
import com.example.sistema_evaluacion.repository.EvaluacionRepository;
import com.example.sistema_evaluacion.repository.PreguntaRepository;
import com.example.sistema_evaluacion.service.PreguntaService;
import com.example.sistema_evaluacion.service.PreguntasParaEstudianteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PreguntaParaEstudianteServiceImpl implements PreguntasParaEstudianteService {
    private final PreguntaRepository preguntaRepository;
    private final EvaluacionEstRepository evaluacionEstRepository;
    private final EvaluacionRepository evaluacionRepository;

    public PreguntaParaEstudianteServiceImpl(PreguntaRepository preguntaRepository, EvaluacionEstRepository evaluacionEstRepository, EvaluacionRepository evaluacionRepository) {
        this.preguntaRepository = preguntaRepository;
        this.evaluacionEstRepository = evaluacionEstRepository;
        this.evaluacionRepository = evaluacionRepository;
    }

    @Override
    public List<PreguntaInfoDTO> preguntasAleatorias(Long idEvaluacion) {
        var preguntas = preguntaRepository.findPreguntasConOpcionesByEvaluacion(idEvaluacion);
        return preguntas.stream().map(this::toDto).toList();
    }

    @Override
    public Double guardarPreguntas(
            List<RespuestaEvalucionDTO> respuestas,
            Long idEvaluacionEst
    ) {

        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findByEvaluacionesEst_IdEvaluacionEst(idEvaluacionEst)
                        .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró la evaluación"));

        EvaluacionEstEntidad evaluacionEstEntidad = evaluacionEstRepository.findById(idEvaluacionEst)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro la evaluacionEst"));

        // Todas las preguntas de la evaluación (con opciones)
        List<PreguntaEntidad> preguntas = preguntaRepository.findPreguntasConOpcionesByEvaluacion(evaluacionEntidad.getIdEvaluacion());

        if (preguntas.isEmpty()) {
            return 0.0;
        }

        // Mapa: idPregunta -> inciso respondido
        Map<Long, String> respuestasMap = respuestas.stream().collect(Collectors.toMap(RespuestaEvalucionDTO::idPregunta, RespuestaEvalucionDTO::inciso));

        int totalPreguntas = preguntas.size();
        int respuestasCorrectas = 0;

        for (PreguntaEntidad pregunta : preguntas) {
            String respuestaEstudiante = respuestasMap.get(pregunta.getIdPregunta());

            if (respuestaEstudiante == null) {
                continue; // no respondió
            }

            if (respuestaEstudiante.equalsIgnoreCase(pregunta.getOpcionCorrecta())) {
                respuestasCorrectas++;
            }
        }

        evaluacionEstEntidad.setNota((respuestasCorrectas * 100.0) / totalPreguntas);
        evaluacionEstRepository.save(evaluacionEstEntidad);
        // Nota sobre 100
        return (respuestasCorrectas * 100.0) / totalPreguntas;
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
