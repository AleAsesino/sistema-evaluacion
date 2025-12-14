package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.dto.BancoInfoDTO;
import com.example.sistema_evaluacion.exception.RecursoNoEncontradoException;
import com.example.sistema_evaluacion.model.BancoEntidad;
import com.example.sistema_evaluacion.model.DocenteEntidad;
import com.example.sistema_evaluacion.repository.BancoRepository;
import com.example.sistema_evaluacion.service.BancoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BancoServiceImpl implements BancoService {
    private final BancoRepository bancoRepository;

    public BancoServiceImpl(BancoRepository bancoRepository) {
        this.bancoRepository = bancoRepository;
    }


    @Override
    public List<BancoInfoDTO> mostrarBancos(Long idDocente) {
        List<BancoEntidad> bancoEntidades = bancoRepository.findByDocente_IdDocente(idDocente);
        return bancoEntidades.stream().map(this::toDto).toList();
    }


    @Override
    public BancoInfoDTO mostrarBancoDetalles(Long idBanco) {
        BancoEntidad bancoEntidad = bancoRepository.findById(idBanco)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el banco"));
        return toDto(bancoEntidad);
    }


    @Override
    public BancoInfoDTO modificarBanco(Long idBanco,String nombre) {
        BancoEntidad bancoEntidad = bancoRepository.findById(idBanco)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el banco"));
        bancoEntidad.setNombre(nombre);

        BancoEntidad bancoEntidadGuardada = bancoRepository.save(bancoEntidad);
        return toDto(bancoEntidadGuardada);
    }


    @Override
    public BancoInfoDTO registrarBanco(Long idDocente, String nombre) {
        BancoEntidad nuevoBanco = new BancoEntidad();
        nuevoBanco.setNombre(nombre);
        DocenteEntidad docenteEntidad = new DocenteEntidad();
        docenteEntidad.setIdDocente(idDocente);
        nuevoBanco.setDocente(docenteEntidad);

        BancoEntidad bancoGuardado = bancoRepository.save(nuevoBanco);
        return toDto(bancoGuardado);
    }


    @Override
    public void eliminarBanco(Long idBanco) {
        bancoRepository.deleteById(idBanco);
    }


    private BancoInfoDTO toDto(BancoEntidad bancoEntidad){
        return new BancoInfoDTO(bancoEntidad.getIdBanco(),bancoEntidad.getNombre());
    }
}
