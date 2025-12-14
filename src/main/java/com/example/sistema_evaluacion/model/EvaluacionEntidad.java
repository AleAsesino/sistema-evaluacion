package com.example.sistema_evaluacion.model;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "evaluacion")
public class EvaluacionEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvaluacion;
    private String nombre;
    private LocalDate fechaInicio;
    private LocalTime horaInicio;
    private LocalTime horaFinal;
    private String estado;
    private String codigo;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDocente")
    private DocenteEntidad docente;


    @ManyToMany
    @JoinTable(
            name = "contiene",
            joinColumns = @JoinColumn(name = "idEvaluacion"),
            inverseJoinColumns = @JoinColumn(name = "idBanco")
    )
    private Set<BancoEntidad> bancos = new HashSet<>();


    @OneToMany(mappedBy = "evaluacion")
    private List<EvaluacionEstEntidad> evaluacionesEst = new ArrayList<>();


    public EvaluacionEntidad() {
    }

    public EvaluacionEntidad(Long idEvaluacion, String nombre, LocalDate fechaInicio, LocalTime horaInicio, LocalTime horaFinal, String estado, String codigo) {
        this.idEvaluacion = idEvaluacion;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.horaInicio = horaInicio;
        this.horaFinal = horaFinal;
        this.estado = estado;
        this.codigo = codigo;
    }

    public Long getIdEvaluacion() {
        return idEvaluacion;
    }

    public void setIdEvaluacion(Long idEvaluacion) {
        this.idEvaluacion = idEvaluacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFinal() {
        return horaFinal;
    }

    public void setHoraFinal(LocalTime horaFinal) {
        this.horaFinal = horaFinal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public DocenteEntidad getDocente() {
        return docente;
    }

    public void setDocente(DocenteEntidad docente) {
        this.docente = docente;
    }

    public Set<BancoEntidad> getBancos() {
        return bancos;
    }

    public void setBancos(Set<BancoEntidad> bancos) {
        this.bancos = bancos;
    }

    public List<EvaluacionEstEntidad> getEvaluacionesEst() {
        return evaluacionesEst;
    }

    public void setEvaluacionesEst(List<EvaluacionEstEntidad> evaluacionesEst) {
        this.evaluacionesEst = evaluacionesEst;
    }
}
