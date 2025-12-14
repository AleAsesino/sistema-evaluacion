package com.example.sistema_evaluacion.repository;

import com.example.sistema_evaluacion.model.BancoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BancoRepository extends JpaRepository<BancoEntidad,Long> {
    List<BancoEntidad> findByDocente_IdDocente(Long idDocente);
    List<BancoEntidad> findByEvaluaciones_IdEvaluacion(Long idEvaluacion);
}
