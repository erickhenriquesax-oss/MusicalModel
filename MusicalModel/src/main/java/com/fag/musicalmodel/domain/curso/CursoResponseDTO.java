package com.fag.musicalmodel.domain.curso;

import com.fag.musicalmodel.domain.instrumento.Instrumento;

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
    public CursoResponseDTO(Curso curso) {
        this(
                curso.getIdCurso(),
                curso.getTitulo(),
                curso.getDescricao(),
                curso.getDuracao(),
                curso.getConteudo(),
                curso.isAtivo(),
                idInstrumento(curso.getInstrumento()),
                curso.getInstrumento() != null ? curso.getInstrumento().getNome() : null
        );
    }

    private static Long idInstrumento(Instrumento instrumento) {
        return instrumento != null ? instrumento.getIdInstrumento() : null;
    }
}
