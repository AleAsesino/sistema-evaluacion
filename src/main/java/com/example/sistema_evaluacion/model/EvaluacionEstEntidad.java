package com.example.sistema_evaluacion.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="evaluacion_est")
public class EvaluacionEstEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvaluacionEst;
    private Integer ci;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private Double nota;
    private String sessionId;


    public EvaluacionEstEntidad() {
    }



    @ManyToOne
    @JoinColumn(name = "idEvaluacion")
    private EvaluacionEntidad evaluacion;

    @OneToMany(mappedBy = "evaluacionEst")
    private List<RespuestaEntidad> respuestas = new ArrayList<>();


    public Long getIdEvaluacionEst() {
        return idEvaluacionEst;
    }

    public void setIdEvaluacionEst(Long idEvaluacionEst) {
        this.idEvaluacionEst = idEvaluacionEst;
    }

    public Integer getCi() {
        return ci;
    }

    public void setCi(Integer ci) {
        this.ci = ci;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public EvaluacionEntidad getEvaluacion() {
        return evaluacion;
    }

    public void setEvaluacion(EvaluacionEntidad evaluacion) {
        this.evaluacion = evaluacion;
    }

    public List<RespuestaEntidad> getRespuestas() {
        return respuestas;
    }

    public void setRespuestas(List<RespuestaEntidad> respuestas) {
        this.respuestas = respuestas;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
