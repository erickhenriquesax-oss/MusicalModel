package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.domain.usuario.Usuario;

public interface SimuladorUseCases {

    Simulador criarSimulador(Usuario usuario);
    Simulador findByUsuarioId(Long idUsuario);
    Simulador updateVolumeMaster(Long idSimulador, Integer volumeMaster);
    void deleteById(Long id);
}
