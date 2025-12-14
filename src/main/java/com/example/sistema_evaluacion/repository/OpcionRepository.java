package com.example.sistema_evaluacion.repository;

import com.example.sistema_evaluacion.model.OpcionEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OpcionRepository extends JpaRepository<OpcionEntidad,Long> {
    List<OpcionEntidad> findByPregunta_Banco_IdBanco(Long idBanco);
}
