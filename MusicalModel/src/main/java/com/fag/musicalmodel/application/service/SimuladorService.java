package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.infrastructure.config.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.canal.CanalModel;
import com.fag.musicalmodel.domain.simulador.SimuladorModel;
import com.fag.musicalmodel.domain.simulador.SimuladorResponseDTO;
import com.fag.musicalmodel.domain.usuario.UsuarioModel;
import com.fag.musicalmodel.adapters.outbound.repository.SimuladorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SimuladorService {

    public static final int VOLUME_MASTER_PADRAO = 80;

    private final SimuladorRepository simuladorRepository;
    private final CanalService canalService;

    public SimuladorService(SimuladorRepository simuladorRepository, CanalService canalService) {
        this.simuladorRepository = simuladorRepository;
        this.canalService = canalService;
    }

    @Transactional
    public SimuladorModel criarSimulador(UsuarioModel usuario) {
        SimuladorModel simulador = new SimuladorModel();
        simulador.setVolume_master(VOLUME_MASTER_PADRAO);
        simulador.setUsuarioModel(usuario);
        simulador = simuladorRepository.save(simulador);

        List<CanalModel> canais = canalService.criarCanaisPadrao(simulador);
        simulador.getCanalModel().addAll(canais);
        return simulador;
    }

    @Transactional
    public SimuladorResponseDTO getSimuladorByUsuarioModel_IdUsuario(Long idUsuario) {
        return simuladorRepository.findByUsuarioModel_IdUsuario(idUsuario)
                .map(SimuladorResponseDTO::new)
                .orElseThrow(() -> new ResourceNotFoundException("Simulador não encontrado para o usuário: " + idUsuario));
    }

    @Transactional
    public void deleteSimulador(Long id){
        if (!simuladorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Simulador não encontrado: " + id);
        }
        simuladorRepository.deleteById(id);
    }

    @Transactional
    public SimuladorResponseDTO updateVolumeMaster(Long idSimulador, Integer volumeMaster) {
        SimuladorModel simulador = simuladorRepository.findById(idSimulador)
                .orElseThrow(() -> new ResourceNotFoundException("Simulador não encontrado: " + idSimulador));
        simulador.setVolume_master(volumeMaster);
        return new SimuladorResponseDTO(simuladorRepository.save(simulador));
    }
}
