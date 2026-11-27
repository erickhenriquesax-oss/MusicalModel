package com.fag.musicalmodel.domain.instrumento;

import java.io.Serializable;

public record InstrumentoResponseDTO(
        Long idInstrumento,
        String nome,
        String descricao
) implements Serializable {
    public InstrumentoResponseDTO(Instrumento instrumento) {
        this(
                instrumento.getIdInstrumento(),
                instrumento.getNome(),
                instrumento.getDescricao()
        );
    }
}
