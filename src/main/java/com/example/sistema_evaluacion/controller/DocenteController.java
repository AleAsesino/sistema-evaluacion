package com.example.sistema_evaluacion.controller;

import com.example.sistema_evaluacion.dto.DocenteInfoDTO;
import com.example.sistema_evaluacion.dto.DocenteRegistroDTO;
import com.example.sistema_evaluacion.service.DocenteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("docente")
public class DocenteController {

    private final DocenteService docenteService;

    public DocenteController(DocenteService docenteService) {
        this.docenteService = docenteService;
    }

    // ---------------------------------------------------------
    // 1) MOSTRAR DATOS DEL DOCENTE (LOGIN / VERIFICACIÓN)
    // ---------------------------------------------------------
    @GetMapping("/login")
    public ResponseEntity<DocenteInfoDTO> mostrarDocente(
            @RequestParam String nombre,
            @RequestParam String password
    ) {
        return ResponseEntity.ok(docenteService.mostrarDocente(nombre, password));
    }

    // ---------------------------------------------------------
    // 2) REGISTRAR UN DOCENTE
    // ---------------------------------------------------------
    @PostMapping("/registrar")
    public ResponseEntity<DocenteInfoDTO> registrarDocente(
            @RequestBody DocenteRegistroDTO dto
    ) {
        return ResponseEntity.ok(docenteService.registrarDocente(dto));
    }

    // ---------------------------------------------------------
    // 3) CAMBIAR CONTRASEÑA DE UN DOCENTE
    // ---------------------------------------------------------
    @PutMapping("/cambiar-password/{idDocente}")
    public ResponseEntity<Void> cambiarPasswordDocente(
            @PathVariable Long idDocente,
            @RequestParam String passwordActual,
            @RequestParam String passwordNuevo
    ) {
        docenteService.cambiarPasswordDocente(idDocente, passwordActual, passwordNuevo);
        return ResponseEntity.noContent().build();
    }

    // ---------------------------------------------------------
    // 4) ELIMINAR DOCENTE
    // ---------------------------------------------------------
    @DeleteMapping("/eliminar/{idDocente}")
    public ResponseEntity<Void> eliminarDocente(@PathVariable Long idDocente) {
        docenteService.eliminarDocente(idDocente);
        return ResponseEntity.noContent().build();
    }
}