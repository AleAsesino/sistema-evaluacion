package com.example.sistema_evaluacion.model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "docente")
public class DocenteEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDocente;
    private String nombre;
    private String password;


    @OneToMany(mappedBy = "docente")
    private List<BancoEntidad> bancos = new ArrayList<>();

    @OneToMany(mappedBy = "docente")
    private List<EvaluacionEntidad> evaluaciones = new ArrayList<>();


    public DocenteEntidad() {
    }

    public DocenteEntidad(Long idDocente, String nombre, String password) {
        this.idDocente = idDocente;
        this.nombre = nombre;
        this.password = password;
    }

    public Long getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(Long idDocente) {
        this.idDocente = idDocente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
