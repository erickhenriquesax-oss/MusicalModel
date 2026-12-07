package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.CanalUseCases;
import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.domain.canal.CanalRepository;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CanalService implements CanalUseCases {

    private final CanalRepository canalRepository;

    public CanalService(CanalRepository canalRepository) {
        this.canalRepository = canalRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Canal> findBySimuladorId(Long idSimulador) {
        return canalRepository.findBySimuladorId(idSimulador);
    }

    @Override
    @Transactional
    public Canal updateCanal(Long id, Canal dados) {
        Canal canal = buscarCanal(id);
        canal.setAgudo(dados.getAgudo());
        canal.setMedio(dados.getMedio());
        canal.setGrave(dados.getGrave());
        canal.setVolume(dados.getVolume());
        return canalRepository.save(canal);
    }

    @Override
    @Transactional
    public Canal renomearCanal(Long id, String nome) {
        Canal canal = buscarCanal(id);
        canal.setNome(nome.trim());
        return canalRepository.save(canal);
    }

    private Canal buscarCanal(Long id) {
        return canalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Canal não encontrado: " + id));
    }
}
