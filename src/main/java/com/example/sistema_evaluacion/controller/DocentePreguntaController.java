package com.example.sistema_evaluacion.controller;

import com.example.sistema_evaluacion.dto.PreguntaInfoDTO;
import com.example.sistema_evaluacion.dto.PreguntaRegistroDTO;
import com.example.sistema_evaluacion.service.PreguntaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docente-pregunta")
public class DocentePreguntaController {
    private final PreguntaService preguntaService;

    public DocentePreguntaController(PreguntaService preguntaService) {
        this.preguntaService = preguntaService;
    }

    // ---------------------------------------------------------
    // 1) LISTAR PREGUNTAS DE UN BANCO
    // ---------------------------------------------------------
    @GetMapping("/banco/{idBanco}")
    public ResponseEntity<List<PreguntaInfoDTO>> preguntasBanco(
            @PathVariable Long idBanco
    ) {
        return ResponseEntity.ok(preguntaService.preguntasBanco(idBanco));
    }

    // ---------------------------------------------------------
    // 2) REGISTRAR UNA PREGUNTA EN UN BANCO
    // ---------------------------------------------------------
    @PostMapping("/registrar/{idBanco}")
    public ResponseEntity<PreguntaInfoDTO> registrarPregunta(
            @RequestBody PreguntaRegistroDTO dto,
            @PathVariable Long idBanco
    ) {
        return ResponseEntity.ok(preguntaService.registrarPregunta(dto, idBanco));
    }

    // ---------------------------------------------------------
    // 3) ELIMINAR UNA PREGUNTA
    // ---------------------------------------------------------
    @DeleteMapping("/eliminar/{idPregunta}")
    public ResponseEntity<Void> eliminarPregunta(@PathVariable Long idPregunta) {
        preguntaService.eliminarPregunta(idPregunta);
        return ResponseEntity.noContent().build();
    }

}
