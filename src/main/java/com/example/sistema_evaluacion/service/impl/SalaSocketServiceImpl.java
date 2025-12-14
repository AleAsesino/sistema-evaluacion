package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.constants.ConfigEv;
import com.example.sistema_evaluacion.dto.*;
import com.example.sistema_evaluacion.exception.OperacionInvalidaException;
import com.example.sistema_evaluacion.exception.RecursoNoEncontradoException;
import com.example.sistema_evaluacion.model.DocenteEntidad;
import com.example.sistema_evaluacion.model.EvaluacionEntidad;
import com.example.sistema_evaluacion.model.EvaluacionEstEntidad;
import com.example.sistema_evaluacion.repository.DocenteRepository;
import com.example.sistema_evaluacion.repository.EvaluacionEstRepository;
import com.example.sistema_evaluacion.repository.EvaluacionRepository;
import com.example.sistema_evaluacion.service.SalaSocketService;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessageType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SalaSocketServiceImpl implements SalaSocketService {
    private final EvaluacionEstRepository evaluacionEstRepository;
    private final EvaluacionRepository evaluacionRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final DocenteRepository docenteRepository;

    public SalaSocketServiceImpl(EvaluacionEstRepository evaluacionEstRepository, EvaluacionRepository evaluacionRepository, SimpMessagingTemplate messagingTemplate, DocenteRepository docenteRepository) {
        this.evaluacionEstRepository = evaluacionEstRepository;
        this.evaluacionRepository = evaluacionRepository;
        this.messagingTemplate = messagingTemplate;
        this.docenteRepository = docenteRepository;
    }

    @Override
    public void agregarUsuario(String codigo, String sessionId, EvaluacionEstRegistroDTO dto) {
        SimpMessageHeaderAccessor headerAccessor = SimpMessageHeaderAccessor.create(SimpMessageType.MESSAGE);
        headerAccessor.setSessionId(sessionId); // <--- ESTO ES VITAL
        headerAccessor.setLeaveMutable(true);

        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findByCodigo(codigo)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro la evaluacion para unirse"));

        if(!evaluacionEntidad.getEstado().equals(ConfigEv.PENDIENTE)){
            throw new OperacionInvalidaException("la evaluacion no esta disponible");
        }
        EvaluacionEstEntidad evaluacionEstEntidad = new EvaluacionEstEntidad();
        evaluacionEstEntidad.setCi(dto.ci());
        evaluacionEstEntidad.setNombres(dto.nombres());
        evaluacionEstEntidad.setApellidoPaterno(dto.apellidoPaterno());
        evaluacionEstEntidad.setApellidoMaterno(dto.apellidoMaterno());
        evaluacionEstEntidad.setSessionId(sessionId);
        evaluacionEstEntidad.setEvaluacion(evaluacionEntidad);
        EvaluacionEstEntidad evaluacionEstGuardada = evaluacionEstRepository.save(evaluacionEstEntidad);

        //ahora mandarle la lista y info de la sala al estudiante
        DocenteEntidad anfitrion = docenteRepository.findByEvaluaciones_IdEvaluacion(evaluacionEntidad.getIdEvaluacion())
                .orElseThrow(()-> new RecursoNoEncontradoException("anfitrion no encontrado"));
        List<EvaluacionEstEntidad> evaluacionesEst = evaluacionEstRepository.findByEvaluacion_IdEvaluacion(evaluacionEntidad.getIdEvaluacion());

        messagingTemplate.convertAndSend(
                "/topic/evaluacion/" + evaluacionEntidad.getCodigo(),
                new SalaInfoDTO(
                        anfitrion.getNombre(),
                        evaluacionEntidad.getNombre(),
                        evaluacionEntidad.getEstado(),
                        evaluacionesEst.stream().map(this::toDtoInfo).toList()
                )
        );

        messagingTemplate.convertAndSendToUser(
                sessionId,
                "/queue/notificacion",
                new SalaInfoResponseDTO(evaluacionEntidad.getIdEvaluacion(),evaluacionEstEntidad.getIdEvaluacionEst()),
                headerAccessor.getMessageHeaders()
        );
        System.out.println("///////////////////////////////////////////////////////////////////////");
        System.out.println("///////////////////////////////////////////////////////////////////////");
        System.out.println("/////////////////////////mando la notificacion/////////////////////////");
        System.out.println("///////////////////       //////////////////////////////////////////////");
        System.out.println("///////////////////////////////////////////////////////////////////////");
        System.out.println(evaluacionEntidad.getIdEvaluacion() + " " + evaluacionEstEntidad.getIdEvaluacionEst());

    }

    @Override
    public void retirarUsuario(Long idEvaluacionEst) {
        EvaluacionEstEntidad evaluacionEstEntidad = evaluacionEstRepository.findById(idEvaluacionEst)
                .orElseThrow(()-> new RecursoNoEncontradoException("usuario de sala no encontrado"));
        evaluacionEstRepository.deleteById(idEvaluacionEst);
        messagingTemplate.convertAndSendToUser(
                evaluacionEstEntidad.getSessionId(),
                "/queue/expulsion",
                "HAS_SIDO_EXPULSADO"
        );

        EvaluacionEntidad evaluacion = evaluacionEstEntidad.getEvaluacion();

        List<EvaluacionEstEntidad> evaluacionesEst =
                evaluacionEstRepository.findByEvaluacion_IdEvaluacion(
                        evaluacion.getIdEvaluacion()
                );

        messagingTemplate.convertAndSend(
                "/topic/evaluacion/" + evaluacion.getCodigo(),
                new SalaInfoDTO(
                        evaluacion.getDocente().getNombre(),
                        evaluacion.getNombre(),
                        evaluacion.getEstado(),
                        evaluacionesEst.stream().map(this::toDtoInfo).toList()
                )
        );


    }




    private EvaluacionEstInfoDTO toDtoInfo(EvaluacionEstEntidad evaluacionEstEntidad){
        return new EvaluacionEstInfoDTO(
                evaluacionEstEntidad.getIdEvaluacionEst(),
                evaluacionEstEntidad.getCi(),
                evaluacionEstEntidad.getNombres(),
                evaluacionEstEntidad.getApellidoPaterno(),
                evaluacionEstEntidad.getApellidoMaterno(),
                evaluacionEstEntidad.getNota()
        );
    }
}
