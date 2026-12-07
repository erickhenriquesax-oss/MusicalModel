package com.fag.musicalmodel.adapters.inbound.dto.instrumento;

import java.io.Serializable;

public record InstrumentoResponseDTO(
        Long idInstrumento,
        String nome,
        String descricao
) implements Serializable {
}
