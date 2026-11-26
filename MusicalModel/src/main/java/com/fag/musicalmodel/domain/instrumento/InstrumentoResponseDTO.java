package com.fag.musicalmodel.domain.instrumento;

import java.io.Serializable;

public record InstrumentoResponseDTO(
        Long idInstrumento,
        String nome,
        String descricao
) implements Serializable {
    public InstrumentoResponseDTO(InstrumentoModel instrumentoModel) {
        this(
                instrumentoModel.getIdInstrumento(),
                instrumentoModel.getNome(),
                instrumentoModel.getDescricao()
        );
    }
}
