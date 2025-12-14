package com.example.sistema_evaluacion.model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pregunta")
public class PreguntaEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPregunta;
    private String enunciado;
    private String opcionCorrecta;

    @OneToMany(mappedBy = "pregunta",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OpcionEntidad> opciones = new ArrayList<>();

    @OneToOne(mappedBy = "pregunta")
    private RespuestaEntidad respuesta;

    @ManyToOne
    @JoinColumn(name = "idBanco")
    private BancoEntidad banco;

    public PreguntaEntidad() {
    }

    public Long getIdPregunta() {
        return idPregunta;
    }

    public void setIdPregunta(Long idPregunta) {
        this.idPregunta = idPregunta;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public String getOpcionCorrecta() {
        return opcionCorrecta;
    }

    public void setOpcionCorrecta(String opcionCorrecta) {
        this.opcionCorrecta = opcionCorrecta;
    }

    public List<OpcionEntidad> getOpciones() {
        return opciones;
    }

    public void setOpciones(List<OpcionEntidad> opciones) {
        this.opciones = opciones;
    }

    public RespuestaEntidad getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(RespuestaEntidad respuesta) {
        this.respuesta = respuesta;
    }

    public BancoEntidad getBanco() {
        return banco;
    }

    public void setBanco(BancoEntidad banco) {
        this.banco = banco;
    }


}
