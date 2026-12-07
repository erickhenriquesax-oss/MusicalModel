package com.fag.musicalmodel.adapters.inbound.dto.matricula;

import com.fag.musicalmodel.domain.matricula.StatusMatricula;

import java.io.Serializable;

public record MatriculaResponseDTO(
        Long idMatricula,
        StatusMatricula status,
        Long idUsuario,
        String nomeUsuario,
        Long idCurso,
        String tituloCurso
) implements Serializable {
}
