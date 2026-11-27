package com.fag.musicalmodel.application.service;


import com.fag.musicalmodel.adapters.outbound.entities.JpaCanalEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaSimuladorEntity;
import com.fag.musicalmodel.domain.canal.CanalNomeRequestDTO;
import com.fag.musicalmodel.domain.canal.CanalRequestDTO;
import com.fag.musicalmodel.domain.canal.CanalResponseDTO;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.adapters.outbound.repository.JpaCanalRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CanalService {

    public static final int QUANTIDADE_CANAIS = 8;
    public static final int VALOR_PADRAO_CANAL = 50;

    private final JpaCanalRepository jpaCanalRepository;

    public CanalService(JpaCanalRepository jpaCanalRepository) {
        this.jpaCanalRepository = jpaCanalRepository;
    }

    @Transactional
    public List<JpaCanalEntity> criarCanaisPadrao(JpaSimuladorEntity simulador) {
        List<JpaCanalEntity> canais = new ArrayList<>();
        for (int i = 1; i <= QUANTIDADE_CANAIS; i++) {
            JpaCanalEntity canal = new JpaCanalEntity();
            canal.setNome("Canal " + i);
            canal.setAgudo(VALOR_PADRAO_CANAL);
            canal.setMedio(VALOR_PADRAO_CANAL);
            canal.setGrave(VALOR_PADRAO_CANAL);
            canal.setVolume(VALOR_PADRAO_CANAL);
            canal.setSimulador(simulador);
            canais.add(canal);
        }
        return jpaCanalRepository.saveAll(canais);
    }

    @Transactional
    public CanalResponseDTO updateCanal(Long id, CanalRequestDTO canalRequestDto) {
        Canal canal = buscarCanal(id);
        canal.setGrave(canalRequestDto.grave());
        canal.setMedio(canalRequestDto.medio());
        canal.setAgudo(canalRequestDto.agudo());
        canal.setVolume(canalRequestDto.volume());
        return new CanalResponseDTO(jpaCanalRepository.save(canal));
    }

    @Transactional
    public CanalResponseDTO renomearCanal(Long id, CanalNomeRequestDTO canalNomeRequestDto) {
        Canal canal = buscarCanal(id);
        canal.setNome(canalNomeRequestDto.nome().trim());
        return new CanalResponseDTO(jpaCanalRepository.save(canal));
    }

    @Transactional
    public List<CanalResponseDTO> findCanalByIdSimulador(Long id) {
        return jpaCanalRepository.findBySimuladorModel_IdSimuladorOrderByIdCanalAsc(id).stream().map(CanalResponseDTO::new).toList();
    }

    private JpaCanalEntity buscarCanal(Long id) {
        return jpaCanalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Canal não encontrado: " + id));
    }
}
