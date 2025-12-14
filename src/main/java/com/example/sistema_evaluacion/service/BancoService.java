package com.example.sistema_evaluacion.service;

import com.example.sistema_evaluacion.dto.BancoInfoDTO;

import java.util.List;

public interface BancoService {
    List<BancoInfoDTO> mostrarBancos(Long idDocente);
    BancoInfoDTO mostrarBancoDetalles(Long idBanco);
    BancoInfoDTO modificarBanco(Long idBanco, String nombre);
    BancoInfoDTO registrarBanco(Long idDocente, String nombre);
    void eliminarBanco(Long idBanco);
}
