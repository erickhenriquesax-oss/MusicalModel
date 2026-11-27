package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.adapters.outbound.entities.JpaCanalEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaSimuladorEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaUsuarioEntity;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.domain.simulador.SimuladorResponseDTO;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.adapters.outbound.repository.JpaSimuladorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SimuladorService {

    public static final int VOLUME_MASTER_PADRAO = 80;

    private final JpaSimuladorRepository jpaSimuladorRepository;
    private final CanalService canalService;

    public SimuladorService(JpaSimuladorRepository jpaSimuladorRepository, CanalService canalService) {
        this.jpaSimuladorRepository = jpaSimuladorRepository;
        this.canalService = canalService;
    }

    @Transactional
    public JpaSimuladorEntity criarSimulador(JpaUsuarioEntity usuario) {
        JpaSimuladorEntity simulador = new JpaSimuladorEntity();
        simulador.setVolume_master(VOLUME_MASTER_PADRAO);
        simulador.setUsuario(usuario);
        simulador = jpaSimuladorRepository.save(simulador);

        List<JpaCanalEntity> canais = canalService.criarCanaisPadrao(simulador);
        simulador.getCanal().addAll(canais);
        return simulador;
    }

    @Transactional
    public SimuladorResponseDTO getSimuladorByUsuarioModel_IdUsuario(Long idUsuario) {
        return jpaSimuladorRepository.findByUsuario_IdUsuario(idUsuario)
                .map(SimuladorResponseDTO::new)
                .orElseThrow(() -> new ResourceNotFoundException("Simulador não encontrado para o usuário: " + idUsuario));
    }

    @Transactional
    public void deleteSimulador(Long id){
        if (!jpaSimuladorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Simulador não encontrado: " + id);
        }
        jpaSimuladorRepository.deleteById(id);
    }

    @Transactional
    public SimuladorResponseDTO updateVolumeMaster(Long idSimulador, Integer volumeMaster) {
        JpaSimuladorEntity simulador = jpaSimuladorRepository.findById(idSimulador)
                .orElseThrow(() -> new ResourceNotFoundException("Simulador não encontrado: " + idSimulador));
        simulador.setVolume_master(volumeMaster);
        return new SimuladorResponseDTO(jpaSimuladorRepository.save(simulador));
    }
}
