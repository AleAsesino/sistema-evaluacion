package com.example.sistema_evaluacion.controller;


import com.example.sistema_evaluacion.dto.BancoInfoDTO;
import com.example.sistema_evaluacion.service.EvaluacionContieneBancoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("contenedor")
public class DocenteEvaluacionContieneBancoController {
    private final EvaluacionContieneBancoService service;

    public DocenteEvaluacionContieneBancoController(EvaluacionContieneBancoService evaluacionContieneBancoService) {
        this.service = evaluacionContieneBancoService;
    }


    /**
     * ➕ Agregar un banco a una evaluación
     * POST /api/evaluaciones/{idEvaluacion}/bancos/{idBanco}
     */
    @PostMapping("/{idEvaluacion}/bancos/{idBanco}")
    public ResponseEntity<Void> agregarBanco(
            @PathVariable Long idEvaluacion,
            @PathVariable Long idBanco
    ) {
        service.EvaluacionAgregaBanco(idEvaluacion, idBanco);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * ❌ Quitar un banco de una evaluación
     * DELETE /api/evaluaciones/{idEvaluacion}/bancos/{idBanco}
     */
    @DeleteMapping("/{idEvaluacion}/bancos/{idBanco}")
    public ResponseEntity<Void> quitarBanco(
            @PathVariable Long idEvaluacion,
            @PathVariable Long idBanco
    ) {
        service.EvaluacionQuitaBanco(idEvaluacion, idBanco);
        return ResponseEntity.noContent().build();
    }

    /**
     * 📄 Listar bancos asociados a una evaluación
     * GET /api/evaluaciones/{idEvaluacion}/bancos
     */
    @GetMapping("/{idEvaluacion}/bancos")
    public ResponseEntity<List<BancoInfoDTO>> listarBancos(
            @PathVariable Long idEvaluacion
    ) {
        return ResponseEntity.ok(
                service.EvaluacionMuestraBancos(idEvaluacion)
        );
    }

}
