package com.example.sistema_evaluacion.repository;

import com.example.sistema_evaluacion.model.RespuestaEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RespuestaRepository extends JpaRepository<RespuestaEntidad,Long> {
}
