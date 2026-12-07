package com.fag.musicalmodel.adapters.inbound.dto.usuario;

import jakarta.validation.constraints.NotEmpty;

public record LoginDTO(
        @NotEmpty(message = "Email é obrigatório preencher")
        String email,

        @NotEmpty(message = "Senha é obrigatório preencher")
        String senha
) {
}
