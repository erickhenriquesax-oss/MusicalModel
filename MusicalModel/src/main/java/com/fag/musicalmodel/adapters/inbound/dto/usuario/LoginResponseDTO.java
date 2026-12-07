package com.fag.musicalmodel.adapters.inbound.dto.usuario;

public record LoginResponseDTO(
        String token,
        Long idUsuario,
        String nome,
        String role,
        Long idInstrumento,
        String nomeInstrumento
) {
}
