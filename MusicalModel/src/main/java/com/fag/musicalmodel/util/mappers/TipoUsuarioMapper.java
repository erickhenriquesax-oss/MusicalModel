package com.fag.musicalmodel.util.mappers;

import com.fag.musicalmodel.adapters.inbound.dto.tipoUsuario.TipoUsuarioResponseDTO;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;

public final class TipoUsuarioMapper {

    private TipoUsuarioMapper() {
    }

    public static TipoUsuarioResponseDTO toResponse(UserRole role) {
        return new TipoUsuarioResponseDTO(role.getCodigo(), role.name());
    }
}
