package com.example.sistema_evaluacion.controller;

import com.example.sistema_evaluacion.dto.EvaluacionEstInfoDTO;
import com.example.sistema_evaluacion.dto.EvaluacionEstRegistroDTO;
import com.example.sistema_evaluacion.dto.PreguntaInfoDTO;
import com.example.sistema_evaluacion.dto.RespuestaEvalucionDTO;
import com.example.sistema_evaluacion.service.EvaluacionEstService;
import com.example.sistema_evaluacion.service.PreguntasParaEstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/evaluacion-estudiante")
public class EvaluacionEstController {
    private final EvaluacionEstService evaluacionEstService;
    private final PreguntasParaEstudianteService preguntasParaEstudianteService;

    public EvaluacionEstController(EvaluacionEstService evaluacionEstService, PreguntasParaEstudianteService preguntasParaEstudianteService) {
        this.evaluacionEstService = evaluacionEstService;
        this.preguntasParaEstudianteService = preguntasParaEstudianteService;
    }

    // ---------------------------------------------------------
    // 1) LISTAR EVALUACIONES DE UNA EVALUACIÓN (por idEvaluacion)
    // ---------------------------------------------------------
    @GetMapping("/{idEvaluacion}")
    public ResponseEntity<List<EvaluacionEstInfoDTO>> mostrarEvaluacionesEst(
            @PathVariable Long idEvaluacion
    ) {
        return ResponseEntity.ok(evaluacionEstService.mostrarEvaluacionesEst(idEvaluacion));
    }


    @GetMapping("/{idEvaluacion}/genera-pregunta")
    public ResponseEntity<List<PreguntaInfoDTO>> generaPreguntas(
            @PathVariable Long idEvaluacion
    ) {
        return ResponseEntity.ok(preguntasParaEstudianteService.preguntasAleatorias(idEvaluacion));
    }


    @PostMapping("/{idEvaluacionEst}/respuestas")
    public ResponseEntity<Double> guardarRespuestas(
            @PathVariable Long idEvaluacionEst,
            @RequestBody List<RespuestaEvalucionDTO> respuestas
    ) {
        Double notaFinal = preguntasParaEstudianteService.guardarPreguntas(respuestas, idEvaluacionEst);
        return ResponseEntity.ok(notaFinal);
    }

}
