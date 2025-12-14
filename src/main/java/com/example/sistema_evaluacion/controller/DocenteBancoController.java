package com.example.sistema_evaluacion.controller;

import com.example.sistema_evaluacion.dto.BancoInfoDTO;
import com.example.sistema_evaluacion.service.BancoService;
import com.example.sistema_evaluacion.service.DocenteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("docente-banco")
public class DocenteBancoController {

    private final BancoService bancoService;

    public DocenteBancoController(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    // -----------------------------
    // 1) LISTAR BANCOS DE UN DOCENTE
    // -----------------------------
    @GetMapping("/{idDocente}")
    public ResponseEntity<List<BancoInfoDTO>> mostrarBancosDeDocente(@PathVariable Long idDocente) {
        return ResponseEntity.ok(bancoService.mostrarBancos(idDocente));
    }

    // -----------------------------
    // 2) DETALLE DE UN BANCO
    // -----------------------------
    @GetMapping("/detalle/{idBanco}")
    public ResponseEntity<BancoInfoDTO> mostrarBancoDetalles(@PathVariable Long idBanco) {
        return ResponseEntity.ok(bancoService.mostrarBancoDetalles(idBanco));
    }

    // -----------------------------
    // 3) REGISTRAR BANCO PARA DOCENTE
    // -----------------------------
    @PostMapping("/registrar/{idDocente}")
    public ResponseEntity<BancoInfoDTO> registrarBanco(
            @PathVariable Long idDocente,
            @RequestParam String nombre
    ) {
        return ResponseEntity.ok(bancoService.registrarBanco(idDocente, nombre));
    }

    // -----------------------------
    // 4) MODIFICAR NOMBRE DE BANCO
    // -----------------------------
    @PutMapping("/modificar/{idBanco}")
    public ResponseEntity<BancoInfoDTO> modificarBanco(
            @PathVariable Long idBanco,
            @RequestParam String nombre
    ) {
        return ResponseEntity.ok(bancoService.modificarBanco(idBanco, nombre));
    }

    // -----------------------------
    // 5) ELIMINAR BANCO
    // -----------------------------
    @DeleteMapping("/eliminar/{idBanco}")
    public ResponseEntity<Void> eliminarBanco(@PathVariable Long idBanco) {
        bancoService.eliminarBanco(idBanco);
        return ResponseEntity.noContent().build();
    }
}