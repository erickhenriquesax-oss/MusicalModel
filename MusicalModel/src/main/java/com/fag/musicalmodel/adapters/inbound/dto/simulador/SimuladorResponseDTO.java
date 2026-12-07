package com.fag.musicalmodel.adapters.inbound.dto.simulador;

import com.fag.musicalmodel.adapters.inbound.dto.canal.CanalResponseDTO;

import java.io.Serializable;
import java.util.List;

public record SimuladorResponseDTO(
        Long idSimulador,
        Integer volumeMaster,
        List<CanalResponseDTO> canais
) implements Serializable {
}
