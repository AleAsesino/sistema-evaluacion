package com.example.sistema_evaluacion.controller;


import com.example.sistema_evaluacion.dto.EvaluacionInfoDTO;
import com.example.sistema_evaluacion.dto.EvaluacionModificarDTO;
import com.example.sistema_evaluacion.dto.EvaluacionRegistroDTO;
import com.example.sistema_evaluacion.service.DocenteService;
import com.example.sistema_evaluacion.service.EvaluacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docente-evaluacion")
public class DocenteEvaluacionController {
    private final EvaluacionService evaluacionService;

    public DocenteEvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping("/{idDocente}")
    public List<EvaluacionInfoDTO> evaluacionesDeDocente(@PathVariable Long idDocente){
        return evaluacionService.evaluaciones(idDocente);
    }

    @PostMapping("/nueva-evaluacion/{idDocente}")
    public EvaluacionInfoDTO registrarEvaluacion(@PathVariable Long idDocente, @RequestBody EvaluacionRegistroDTO dto){
        return evaluacionService.registrarEvalucion(idDocente,dto);
    }

    // 🗑 ELIMINAR EVALUACIÓN
    @DeleteMapping("/{idEvaluacion}")
    public void eliminarEvaluacion(
            @PathVariable Long idEvaluacion
    ) {
        evaluacionService.eliminarEvaluacion(idEvaluacion);
    }

    // ✏ MODIFICAR EVALUACIÓN
    @PutMapping("/modificar")
    public EvaluacionInfoDTO modificarEvaluacion(
            @RequestBody EvaluacionModificarDTO dto
    ) {
        return evaluacionService.modificarEvaluacion(dto);
    }

    // 🚪 ABRIR SALA (WebSocket)
    @PostMapping("/{idEvaluacion}/abrir-sala")
    public void abrirSala(
            @PathVariable Long idEvaluacion
    ) {
        evaluacionService.abrirSalaEvaluacion(idEvaluacion);
    }

    // ▶ INICIAR EVALUACIÓN
    @PostMapping("/{idEvaluacion}/iniciar")
    public void iniciarEvaluacion(
            @PathVariable Long idEvaluacion
    ) {
        evaluacionService.evaluacionIniciada(idEvaluacion);
    }

    // ⏹ FINALIZAR EVALUACIÓN
    @PostMapping("/{idEvaluacion}/finalizar")
    public void finalizarEvaluacion(
            @PathVariable Long idEvaluacion
    ) {
        evaluacionService.evaluacionFinalizada(idEvaluacion);
    }




}
