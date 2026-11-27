package com.fag.musicalmodel.domain.matricula;

import java.io.Serializable;

public record MatriculaResponseDTO(
        Long idMatricula,
        StatusMatricula status,
        Long idUsuario,
        String nomeUsuario,
        Long idCurso,
        String tituloCurso
) implements Serializable {
    public MatriculaResponseDTO(Matricula matricula) {
        this(
                matricula.getIdMatricula(),
                matricula.getStatus(),
                matricula.getUsuario().getIdUsuario(),
                matricula.getUsuario().getNome(),
                matricula.getCurso().getIdCurso(),
                matricula.getCurso().getTitulo()
        );
    }
}
