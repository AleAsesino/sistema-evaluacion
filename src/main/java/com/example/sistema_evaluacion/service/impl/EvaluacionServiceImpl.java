package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.constants.ConfigEv;
import com.example.sistema_evaluacion.dto.*;
import com.example.sistema_evaluacion.exception.OperacionInvalidaException;
import com.example.sistema_evaluacion.exception.RecursoNoEncontradoException;
import com.example.sistema_evaluacion.model.DocenteEntidad;
import com.example.sistema_evaluacion.model.EvaluacionEntidad;
import com.example.sistema_evaluacion.repository.EvaluacionRepository;
import com.example.sistema_evaluacion.service.EvaluacionService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EvaluacionServiceImpl implements EvaluacionService {

    private static final String ALPHANUM = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private final EvaluacionRepository evaluacionRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public EvaluacionServiceImpl(EvaluacionRepository evaluacionRepository, SimpMessagingTemplate messagingTemplate) {
        this.evaluacionRepository = evaluacionRepository;
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public List<EvaluacionInfoDTO> evaluaciones(Long idDocente) {
        return evaluacionRepository.findByDocente_IdDocente(idDocente).stream().map(this::toDTO).toList();
    }

    @Override
    public EvaluacionInfoDTO registrarEvalucion(Long idDocente, EvaluacionRegistroDTO dto) {
        EvaluacionEntidad nuevaEvaluacion = new EvaluacionEntidad();
        nuevaEvaluacion.setNombre(dto.nombre());
        nuevaEvaluacion.setFechaInicio(dto.fechaInicio());
        nuevaEvaluacion.setHoraInicio(dto.horaInicio());
        nuevaEvaluacion.setHoraFinal(dto.horaFinal());
        nuevaEvaluacion.setCodigo(generarCodigoUnico());
        nuevaEvaluacion.setEstado(ConfigEv.CERRADA);

        DocenteEntidad docenteEntidad = new DocenteEntidad();
        docenteEntidad.setIdDocente(idDocente);

        nuevaEvaluacion.setDocente(docenteEntidad);
        EvaluacionEntidad evaluacionGuardada = evaluacionRepository.save(nuevaEvaluacion);
        return toDTO(evaluacionGuardada);
    }

    @Override
    public void eliminarEvaluacion(Long idEvaluacion) {
        evaluacionRepository.deleteById(idEvaluacion);
    }

    @Override
    public EvaluacionInfoDTO modificarEvaluacion(EvaluacionModificarDTO dto) {
        EvaluacionEntidad evaluacionGuardada = evaluacionRepository.findById(dto.idEvaluacion())
                .orElseThrow(()-> new RecursoNoEncontradoException("evaluacion no encontrada"));
        evaluacionGuardada.setNombre(dto.nombre());
        evaluacionGuardada.setFechaInicio(dto.fechaInicio());
        evaluacionGuardada.setHoraInicio(dto.horaInicio());
        evaluacionGuardada.setHoraFinal(dto.horaFinal());

        EvaluacionEntidad evaluacionModificada = evaluacionRepository.save(evaluacionGuardada);
        return toDTO(evaluacionModificada);
    }

    @Override
    public void abrirSalaEvaluacion(Long idEvaluacion) {
        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findById(idEvaluacion)
                .orElseThrow(()-> new RecursoNoEncontradoException("evaluacion no encontrada"));
        if(evaluacionEntidad.getEstado().equals(ConfigEv.CERRADA)){
            evaluacionEntidad.setEstado(ConfigEv.PENDIENTE);
            evaluacionRepository.save(evaluacionEntidad);
        }else{
            throw new OperacionInvalidaException("no se puede abrir sala");
        }
    }

    @Override
    public void evaluacionIniciada(Long idEvaluacion) {
        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findById(idEvaluacion)
                .orElseThrow(()-> new RecursoNoEncontradoException("evaluacion no encontrada"));
        if(evaluacionEntidad.getEstado().equals(ConfigEv.PENDIENTE)){
            evaluacionEntidad.setEstado(ConfigEv.INICIADA);
            evaluacionRepository.save(evaluacionEntidad);
            messagingTemplate.convertAndSend(
                    "/topic/evaluacion/" + evaluacionEntidad.getCodigo(),
                    new SalaInfoDTO(
                            "cualquier",
                            evaluacionEntidad.getNombre(),
                            evaluacionEntidad.getEstado(),
                            null
                    )
            );
        }else{
            throw new OperacionInvalidaException("no se puede iniciar una evaluacion finalizada");
        }
    }

    @Override
    public void evaluacionFinalizada(Long idEvaluacion) {
        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findById(idEvaluacion)
                .orElseThrow(()-> new RecursoNoEncontradoException("evaluacion no encontrada"));
        if(evaluacionEntidad.getEstado().equals(ConfigEv.INICIADA)){
            evaluacionEntidad.setEstado(ConfigEv.FINALIZADA);
            evaluacionRepository.save(evaluacionEntidad);
            messagingTemplate.convertAndSend(
                    "/topic/evaluacion/" + evaluacionEntidad.getCodigo(),
                    new SalaInfoDTO(
                            "cualquier",
                            evaluacionEntidad.getNombre(),
                            evaluacionEntidad.getEstado(),
                            null
                    )
            );
        }else{
            throw new OperacionInvalidaException("no se puede cerrar la evaluacion si no inicio");
        }
    }


    private EvaluacionInfoDTO toDTO(EvaluacionEntidad evaluacionEntidad){
        return new EvaluacionInfoDTO(
                evaluacionEntidad.getIdEvaluacion(),
                evaluacionEntidad.getNombre(),
                evaluacionEntidad.getFechaInicio(),
                evaluacionEntidad.getHoraInicio(),
                evaluacionEntidad.getHoraFinal(),
                evaluacionEntidad.getEstado(),
                evaluacionEntidad.getCodigo()
        );
    }

    private String generarCodigoAleatorio() {
        StringBuilder sb = new StringBuilder(6);
        for (int i = 0; i < 6; i++) {
            int index = (int) (Math.random() * ALPHANUM.length());
            sb.append(ALPHANUM.charAt(index));
        }
        return sb.toString();
    }

    private String generarCodigoUnico() {
        String codigo;
        do {
            codigo = generarCodigoAleatorio();
        } while (evaluacionRepository.existsByCodigo(codigo));
        return codigo;
    }
}
