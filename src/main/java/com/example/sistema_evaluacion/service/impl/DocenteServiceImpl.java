package com.example.sistema_evaluacion.service.impl;

import com.example.sistema_evaluacion.dto.DocenteInfoDTO;
import com.example.sistema_evaluacion.dto.DocenteRegistroDTO;
import com.example.sistema_evaluacion.exception.OperacionInvalidaException;
import com.example.sistema_evaluacion.exception.RecursoNoEncontradoException;
import com.example.sistema_evaluacion.model.DocenteEntidad;
import com.example.sistema_evaluacion.repository.DocenteRepository;
import com.example.sistema_evaluacion.service.DocenteService;
import org.springframework.stereotype.Service;

@Service
public class DocenteServiceImpl implements DocenteService {
    private final DocenteRepository docenteRepository;

    public DocenteServiceImpl(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }


    @Override
    public DocenteInfoDTO mostrarDocente(String nombre, String password) {
        DocenteEntidad docenteGuardado = docenteRepository.findByNombre(nombre)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el docente"));
        if(!docenteGuardado.getPassword().equals(password)){
            throw new OperacionInvalidaException("credenciales incorrectas");
        }
        return toDto(docenteGuardado);
    }

    @Override
    public DocenteInfoDTO registrarDocente(DocenteRegistroDTO dto) {
        DocenteEntidad docenteNuevo = new DocenteEntidad();
        docenteNuevo.setNombre(dto.nombre());
        docenteNuevo.setPassword(dto.password());
        DocenteEntidad docenteGuardado = docenteRepository.save(docenteNuevo);
        return toDto(docenteGuardado);
    }

    @Override
    public void cambiarPasswordDocente(Long idDocente, String passwordActual, String passwordNuevo) {
        DocenteEntidad docenteGuardado = docenteRepository.findById(idDocente)
                .orElseThrow(()-> new RecursoNoEncontradoException("no se encontro el docente"));
        if(docenteGuardado.getPassword().equals(passwordActual)){
            docenteGuardado.setPassword(passwordNuevo);
        }
        docenteRepository.save(docenteGuardado);
    }

    @Override
    public void eliminarDocente(Long idDocente) {
        docenteRepository.deleteById(idDocente);
    }


    private DocenteInfoDTO toDto(DocenteEntidad docenteEntidad){
        return new DocenteInfoDTO(
                docenteEntidad.getIdDocente(),
                docenteEntidad.getNombre()
        );
    }
}
