package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.CanalUseCases;
import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.domain.canal.CanalRepository;
import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.domain.simulador.SimuladorRepository;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CanalService implements CanalUseCases {

    private final CanalRepository canalRepository;
    private final SimuladorRepository simuladorRepository;

    public CanalService(CanalRepository canalRepository, SimuladorRepository simuladorRepository) {
        this.canalRepository = canalRepository;
        this.simuladorRepository = simuladorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Canal> findBySimuladorId(Long idSimulador, Long idSolicitante, boolean admin) {
        Simulador simulador = simuladorRepository.findById(idSimulador)
                .orElseThrow(() -> new ResourceNotFoundException("Simulador não encontrado: " + idSimulador));
        Permissao.exigirDono(simulador.getUsuario().getIdUsuario(), idSolicitante, admin,
                "Você só pode consultar os canais do seu próprio simulador");
        return canalRepository.findBySimuladorId(idSimulador);
    }

    @Override
    @Transactional
    public Canal updateCanal(Long id, Canal dados, Long idSolicitante, boolean admin) {
        Canal canal = buscarCanalDoSolicitante(id, idSolicitante, admin);
        canal.setAgudo(dados.getAgudo());
        canal.setMedio(dados.getMedio());
        canal.setGrave(dados.getGrave());
        canal.setVolume(dados.getVolume());
        return canalRepository.save(canal);
    }

    @Override
    @Transactional
    public Canal renomearCanal(Long id, String nome, Long idSolicitante, boolean admin) {
        Canal canal = buscarCanalDoSolicitante(id, idSolicitante, admin);
        canal.setNome(nome.trim());
        return canalRepository.save(canal);
    }

    private Canal buscarCanalDoSolicitante(Long id, Long idSolicitante, boolean admin) {
        Canal canal = buscarCanal(id);
        Permissao.exigirDono(canalRepository.findIdUsuarioDono(id).orElse(null), idSolicitante, admin,
                "Você só pode alterar os canais do seu próprio simulador");
        return canal;
    }

    private Canal buscarCanal(Long id) {
        return canalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Canal não encontrado: " + id));
    }
}
