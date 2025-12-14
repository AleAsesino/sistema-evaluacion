package com.example.sistema_evaluacion.repository;

import com.example.sistema_evaluacion.model.EvaluacionEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface EvaluacionRepository extends JpaRepository<EvaluacionEntidad,Long> {
    List<EvaluacionEntidad> findByDocente_IdDocente(Long idDocente);
    boolean existsByCodigo(String codigo);
    Optional<EvaluacionEntidad> findByCodigo(String codigo);
    Optional<EvaluacionEntidad> findByEvaluacionesEst_IdEvaluacionEst(Long idEvaluacionEst);
}
