package com.example.sistema_evaluacion.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "banco")
public class BancoEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBanco;
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "idDocente")
    private DocenteEntidad docente;

    @ManyToMany(mappedBy = "bancos")
    private Set<EvaluacionEntidad> evaluaciones = new HashSet<>();

    @OneToMany(mappedBy = "banco")
    private List<PreguntaEntidad> preguntas = new ArrayList<>();


    public BancoEntidad() {
    }

    public BancoEntidad(Long idBanco, String nombre, DocenteEntidad docente) {
        this.idBanco = idBanco;
        this.nombre = nombre;
        this.docente = docente;
    }

    public Long getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(Long idBanco) {
        this.idBanco = idBanco;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public DocenteEntidad getDocente() {
        return docente;
    }

    public void setDocente(DocenteEntidad docente) {
        this.docente = docente;
    }
}
