package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.dto.BancoInfoDTO;
import com.example.sistema_evaluacion.exception.RecursoNoEncontradoException;
import com.example.sistema_evaluacion.model.BancoEntidad;
import com.example.sistema_evaluacion.model.EvaluacionEntidad;
import com.example.sistema_evaluacion.repository.BancoRepository;
import com.example.sistema_evaluacion.repository.EvaluacionRepository;
import com.example.sistema_evaluacion.service.EvaluacionContieneBancoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionContieneBancoImpl implements EvaluacionContieneBancoService {
    private final EvaluacionRepository evaluacionRepository;
    private final BancoRepository bancoRepository;

    public EvaluacionContieneBancoImpl(EvaluacionRepository evaluacionRepository, BancoRepository bancoRepository) {
        this.evaluacionRepository = evaluacionRepository;
        this.bancoRepository = bancoRepository;
    }


    @Override
    public void EvaluacionAgregaBanco(Long idEvalucion, Long idBanco) {
        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findById(idEvalucion)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el evaluacion"));
        BancoEntidad bancoEntidad = bancoRepository.findById(idBanco)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el banco"));
        evaluacionEntidad.getBancos().add(bancoEntidad);
        evaluacionRepository.save(evaluacionEntidad);
    }

    @Override
    public void EvaluacionQuitaBanco(Long idEvaluacion, Long idBanco) {
        EvaluacionEntidad evaluacionEntidad = evaluacionRepository.findById(idEvaluacion)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el evaluacion"));
        BancoEntidad bancoEntidad = bancoRepository.findById(idBanco)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el banco"));
        evaluacionEntidad.getBancos().remove(bancoEntidad);
        evaluacionRepository.save(evaluacionEntidad);
    }

    @Override
    public List<BancoInfoDTO> EvaluacionMuestraBancos(Long idEvaluacion) {
        var bancos = bancoRepository.findByEvaluaciones_IdEvaluacion(idEvaluacion);
        return bancos.stream().map(this::toDto).toList();
    }



    private BancoInfoDTO toDto(BancoEntidad bancoEntidad){
        return new BancoInfoDTO(bancoEntidad.getIdBanco(),bancoEntidad.getNombre());
    }
}
