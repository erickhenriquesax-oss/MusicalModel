package com.fag.musicalmodel.domain.simulador;

import com.fag.musicalmodel.domain.canal.CanalResponseDTO;

import java.io.Serializable;
import java.util.List;

public record SimuladorResponseDTO(
        Long idSimulador,
        Integer volumeMaster,
        List<CanalResponseDTO> canais
) implements Serializable {

    public SimuladorResponseDTO(Simulador simulador) {
        this(
                simulador.getIdSimulador(),
                simulador.getVolumeMaster(),
                simulador.getCanais().stream().map(CanalResponseDTO::new).toList()
        );
    }
}
