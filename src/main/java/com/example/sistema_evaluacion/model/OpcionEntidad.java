package com.example.sistema_evaluacion.model;


import jakarta.persistence.*;

@Entity
@Table(name = "opcion")
public class OpcionEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOpcion;
    private String enunciado;
    private String inciso;


    @ManyToOne
    @JoinColumn(name = "idPregunta")
    private PreguntaEntidad pregunta;

    public OpcionEntidad() {
    }



    public Long getIdOpcion() {
        return idOpcion;
    }

    public void setIdOpcion(Long idOpcion) {
        this.idOpcion = idOpcion;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public String getInciso() {
        return inciso;
    }

    public void setInciso(String inciso) {
        this.inciso = inciso;
    }

    public PreguntaEntidad getPregunta() {
        return pregunta;
    }

    public void setPregunta(PreguntaEntidad pregunta) {
        this.pregunta = pregunta;
    }
}
