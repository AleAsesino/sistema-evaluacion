package com.example.sistema_evaluacion.repository;

import com.example.sistema_evaluacion.model.DocenteEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocenteRepository extends JpaRepository<DocenteEntidad,Long> {
    Optional<DocenteEntidad> findByNombre(String nombre);

    Optional<DocenteEntidad> findByEvaluaciones_IdEvaluacion(Long idEvaluacion);
}