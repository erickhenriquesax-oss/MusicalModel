package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.domain.usuario.Usuario;

public interface SimuladorUseCases {

    Simulador criarSimulador(Usuario usuario);
    Simulador findByUsuarioId(Long idUsuario, Long idSolicitante, boolean admin);
    Simulador updateVolumeMaster(Long idSimulador, Integer volumeMaster, Long idSolicitante, boolean admin);
    void deleteById(Long id);
}
