package com.fag.musicalmodel.adapters.inbound.dto.tipoUsuario;

import java.io.Serializable;

public record TipoUsuarioResponseDTO(
        Long idTipoUsuario,
        String descricao
) implements Serializable {
}
