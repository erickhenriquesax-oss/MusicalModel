package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.SimuladorUseCases;
import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.domain.simulador.SimuladorRepository;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SimuladorService implements SimuladorUseCases {

    private final SimuladorRepository simuladorRepository;

    public SimuladorService(SimuladorRepository simuladorRepository) {
        this.simuladorRepository = simuladorRepository;
    }

    @Override
    @Transactional
    public Simulador criarSimulador(Usuario usuario) {
        return simuladorRepository.save(Simulador.criarPadrao(usuario));
    }

    @Override
    @Transactional(readOnly = true)
    public Simulador findByUsuarioId(Long idUsuario) {
        return simuladorRepository.findByUsuarioId(idUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Simulador não encontrado para o usuário: " + idUsuario));
    }

    @Override
    @Transactional
    public Simulador updateVolumeMaster(Long idSimulador, Integer volumeMaster) {
        Simulador simulador = buscarSimulador(idSimulador);
        simulador.setVolumeMaster(volumeMaster);
        return simuladorRepository.save(simulador);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        buscarSimulador(id);
        simuladorRepository.delete(id);
    }

    private Simulador buscarSimulador(Long id) {
        return simuladorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Simulador não encontrado: " + id));
    }
}
