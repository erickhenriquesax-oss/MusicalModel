package com.fag.musicalmodel.domain.tipoUsuario;

import java.io.Serializable;

public record TipoUsuarioResponseDTO(
        Long idTipoUsuario,
        String descricao
) implements Serializable {

    public TipoUsuarioResponseDTO(UserRole tipoUsuario) {
        this(
                tipoUsuario.getCodigo(),
                tipoUsuario.name()
        );
    }
}
