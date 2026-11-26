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
    public MatriculaResponseDTO(MatriculaModel matricula) {
        this(
                matricula.getIdMatricula(),
                matricula.getStatus(),
                matricula.getUsuarioModel().getIdUsuario(),
                matricula.getUsuarioModel().getNome(),
                matricula.getCursoModel().getIdCurso(),
                matricula.getCursoModel().getTitulo()
        );
    }
}
