package com.fag.musicalmodel.domain.matricula;

import jakarta.validation.constraints.NotNull;

public record MatriculaRequestDTO(
        @NotNull(message = "O ID do usuário é obrigatório")
        Long idUsuario,

        @NotNull(message = "O ID do curso é obrigatório")
        Long idCurso
) {
}
