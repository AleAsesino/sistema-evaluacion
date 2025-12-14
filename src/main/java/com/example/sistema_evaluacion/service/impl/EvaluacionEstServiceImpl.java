package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.dto.EvaluacionEstInfoDTO;
import com.example.sistema_evaluacion.dto.EvaluacionEstRegistroDTO;
import com.example.sistema_evaluacion.dto.EvaluacionInfoEstudianteDTO;
import com.example.sistema_evaluacion.exception.RecursoNoEncontradoException;
import com.example.sistema_evaluacion.model.DocenteEntidad;
import com.example.sistema_evaluacion.model.EvaluacionEntidad;
import com.example.sistema_evaluacion.model.EvaluacionEstEntidad;
import com.example.sistema_evaluacion.repository.EvaluacionEstRepository;
import com.example.sistema_evaluacion.repository.EvaluacionRepository;
import com.example.sistema_evaluacion.service.EvaluacionEstService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionEstServiceImpl implements EvaluacionEstService {
    private final EvaluacionEstRepository evaluacionEstRepository;
    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionEstServiceImpl(EvaluacionEstRepository evaluacionEstRepository, EvaluacionRepository evaluacionRepository) {
        this.evaluacionEstRepository = evaluacionEstRepository;
        this.evaluacionRepository = evaluacionRepository;
    }

    @Override
    public EvaluacionInfoEstudianteDTO estudianteEntraEvaluacion(String codigo) {
        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findByCodigo(codigo)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro la evaluacion"));
        DocenteEntidad docenteEntidad = evaluacionEntidad.getDocente();
        return new EvaluacionInfoEstudianteDTO(
                evaluacionEntidad.getIdEvaluacion(),
                evaluacionEntidad.getNombre(),
                docenteEntidad.getNombre()
        );
    }

    @Override
    public List<EvaluacionEstInfoDTO> mostrarEvaluacionesEst(Long idEvaluacion) {
        var evaluaciones = evaluacionEstRepository.findByEvaluacion_IdEvaluacion(idEvaluacion);
        return evaluaciones.stream().map(this::toDtoInfo).toList();
    }

    @Override
    public EvaluacionEstInfoDTO registrarEvaluacionEst(EvaluacionEstRegistroDTO dto) {
        EvaluacionEstEntidad evaluacionEstEntidad = new EvaluacionEstEntidad();
        evaluacionEstEntidad.setCi(dto.ci());
        evaluacionEstEntidad.setNombres(dto.nombres());
        evaluacionEstEntidad.setApellidoPaterno(dto.apellidoPaterno());
        evaluacionEstEntidad.setApellidoMaterno(dto.apellidoMaterno());
        EvaluacionEstEntidad evaluacionEstGuardada = evaluacionEstRepository.save(evaluacionEstEntidad);
        return toDtoInfo(evaluacionEstGuardada);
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
