package com.fag.musicalmodel.domain.canal;

import java.io.Serializable;

public record CanalResponseDTO(
        Long idCanal,
        String nome,
        Integer agudo,
        Integer medio,
        Integer grave,
        Integer volume
) implements Serializable {

    public CanalResponseDTO(Canal canal) {
        this(
                canal.getIdCanal(),
                canal.getNome(),
                canal.getAgudo(),
                canal.getMedio(),
                canal.getGrave(),
                canal.getVolume()
        );
    }
}
