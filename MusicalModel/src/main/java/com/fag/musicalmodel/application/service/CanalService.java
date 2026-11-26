package com.fag.musicalmodel.application.service;


import com.fag.musicalmodel.domain.canal.CanalNomeRequestDTO;
import com.fag.musicalmodel.domain.canal.CanalRequestDTO;
import com.fag.musicalmodel.domain.canal.CanalResponseDTO;
import com.fag.musicalmodel.infrastructure.config.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.canal.CanalModel;
import com.fag.musicalmodel.domain.simulador.SimuladorModel;
import com.fag.musicalmodel.adapters.outbound.repository.CanalRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CanalService {

    public static final int QUANTIDADE_CANAIS = 8;
    public static final int VALOR_PADRAO_CANAL = 50;

    private final CanalRepository canalRepository;

    public CanalService(CanalRepository canalRepository) {
        this.canalRepository = canalRepository;
    }

    @Transactional
    public List<CanalModel> criarCanaisPadrao(SimuladorModel simulador) {
        List<CanalModel> canais = new ArrayList<>();
        for (int i = 1; i <= QUANTIDADE_CANAIS; i++) {
            CanalModel canal = new CanalModel();
            canal.setNome("Canal " + i);
            canal.setAgudo(VALOR_PADRAO_CANAL);
            canal.setMedio(VALOR_PADRAO_CANAL);
            canal.setGrave(VALOR_PADRAO_CANAL);
            canal.setVolume(VALOR_PADRAO_CANAL);
            canal.setSimuladorModel(simulador);
            canais.add(canal);
        }
        return canalRepository.saveAll(canais);
    }

    @Transactional
    public CanalResponseDTO updateCanal(Long id, CanalRequestDTO canalRequestDto) {
        CanalModel canalModel = buscarCanal(id);
        canalModel.setGrave(canalRequestDto.grave());
        canalModel.setMedio(canalRequestDto.medio());
        canalModel.setAgudo(canalRequestDto.agudo());
        canalModel.setVolume(canalRequestDto.volume());
        return new CanalResponseDTO(canalRepository.save(canalModel));
    }

    @Transactional
    public CanalResponseDTO renomearCanal(Long id, CanalNomeRequestDTO canalNomeRequestDto) {
        CanalModel canalModel = buscarCanal(id);
        canalModel.setNome(canalNomeRequestDto.nome().trim());
        return new CanalResponseDTO(canalRepository.save(canalModel));
    }

    @Transactional
    public List<CanalResponseDTO> findCanalByIdSimulador(Long id) {
        return canalRepository.findBySimuladorModel_IdSimuladorOrderByIdCanalAsc(id).stream().map(CanalResponseDTO::new).toList();
    }

    private CanalModel buscarCanal(Long id) {
        return canalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Canal não encontrado: " + id));
    }
}
