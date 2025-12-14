package com.example.sistema_evaluacion.model;

import jakarta.persistence.*;

@Entity
@Table(name = "respuesta")
public class RespuestaEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRespuesta;
    private String incisoElegido;

    @OneToOne
    @JoinColumn(name = "idPregunta")
    private PreguntaEntidad pregunta;


    @ManyToOne
    @JoinColumn(name = "idEvaluacionEst")
    private EvaluacionEstEntidad evaluacionEst;




    public RespuestaEntidad() {
    }

    public RespuestaEntidad(Long idRespuesta, String incisoElegido) {
        this.idRespuesta = idRespuesta;
        this.incisoElegido = incisoElegido;
    }

    public Long getIdRespuesta() {
        return idRespuesta;
    }

    public void setIdRespuesta(Long idRespuesta) {
        this.idRespuesta = idRespuesta;
    }

    public String getIncisoElegido() {
        return incisoElegido;
    }

    public void setIncisoElegido(String incisoElegido) {
        this.incisoElegido = incisoElegido;
    }
}
