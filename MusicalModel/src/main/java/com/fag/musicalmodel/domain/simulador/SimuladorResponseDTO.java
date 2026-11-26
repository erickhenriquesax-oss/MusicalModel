package com.fag.musicalmodel.domain.simulador;

import com.fag.musicalmodel.domain.canal.CanalResponseDTO;

import java.io.Serializable;
import java.util.List;

public record SimuladorResponseDTO(
        Long idSimulador,
        Integer volumeMaster,
        List<CanalResponseDTO> canais
) implements Serializable {

    public SimuladorResponseDTO(SimuladorModel simuladorModel) {
        this(
                simuladorModel.getIdSimulador(),
                simuladorModel.getVolume_master(),
                simuladorModel.getCanalModel().stream().map(CanalResponseDTO::new).toList()
        );
    }
}
