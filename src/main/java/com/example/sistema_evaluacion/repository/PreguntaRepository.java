package com.example.sistema_evaluacion.repository;

import com.example.sistema_evaluacion.model.PreguntaEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PreguntaRepository extends JpaRepository<PreguntaEntidad,Long> {
    @Query("""
    SELECT p FROM PreguntaEntidad p
    LEFT JOIN FETCH p.opciones
    WHERE p.banco.idBanco = :idBanco
    """)
    List<PreguntaEntidad> findPreguntasConOpciones(Long idBanco);


    List<PreguntaEntidad> findByBanco_IdBanco(Long idBanco);



    @Query("""
    SELECT DISTINCT p
    FROM PreguntaEntidad p
    JOIN FETCH p.opciones o
    JOIN p.banco b
    JOIN b.evaluaciones e
    WHERE e.idEvaluacion = :idEvaluacion
    """)
    List<PreguntaEntidad> findPreguntasConOpcionesByEvaluacion(
            @Param("idEvaluacion") Long idEvaluacion
    );

}
