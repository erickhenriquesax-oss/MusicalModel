package com.fag.musicalmodel.adapters.inbound.dto.canal;

import java.io.Serializable;

public record CanalResponseDTO(
        Long idCanal,
        String nome,
        Integer agudo,
        Integer medio,
        Integer grave,
        Integer volume
) implements Serializable {
}
