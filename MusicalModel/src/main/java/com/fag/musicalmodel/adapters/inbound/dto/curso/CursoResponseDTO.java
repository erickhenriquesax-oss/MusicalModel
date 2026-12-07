package com.fag.musicalmodel.adapters.inbound.dto.curso;

import java.io.Serializable;

public record CursoResponseDTO(
        Long idCurso,
        String titulo,
        String descricao,
        int duracao,
        String conteudo,
        boolean ativo,
        Long idInstrumento,
        String nomeInstrumento
) implements Serializable {
}
