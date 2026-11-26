package com.fag.musicalmodel.domain.tipoUsuario;

import java.io.Serializable;

public record TipoUsuarioResponseDTO(
        Long idTipoUsuario,
        String descricao
) implements Serializable {

    public TipoUsuarioResponseDTO(TipoUsuarioModel tipoUsuarioModel) {
        this(
                tipoUsuarioModel.getIdTipoUsuario(),
                tipoUsuarioModel.getDescricao()
        );
    }
}
