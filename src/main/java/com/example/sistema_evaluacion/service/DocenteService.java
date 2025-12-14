package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.DocenteInfoDTO;
import com.example.sistema_evaluacion.dto.DocenteRegistroDTO;

public interface DocenteService {
    DocenteInfoDTO mostrarDocente(String nombre, String password);
    DocenteInfoDTO registrarDocente(DocenteRegistroDTO dto);
    void cambiarPasswordDocente(Long idDocente, String passwordActual, String passwordNuevo);
    void eliminarDocente(Long idDocente);
}
