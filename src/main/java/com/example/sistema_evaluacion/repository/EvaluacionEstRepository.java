package com.example.sistema_evaluacion.repository;

import com.example.sistema_evaluacion.model.EvaluacionEstEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluacionEstRepository extends JpaRepository<EvaluacionEstEntidad, Long> {
    List<EvaluacionEstEntidad> findByEvaluacion_IdEvaluacion(Long idEvaluacion);

}
