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

    public CanalResponseDTO(CanalModel canalModel) {
        this(
                canalModel.getIdCanal(),
                canalModel.getNome(),
                canalModel.getAgudo(),
                canalModel.getMedio(),
                canalModel.getGrave(),
                canalModel.getVolume()
        );
    }
}
