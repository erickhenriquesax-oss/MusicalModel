package com.fag.musicalmodel.domain.usuario;

public record LoginResponseDTO(
        String token,
        Long idUsuario,
        String nome,
        String role,
        Long idInstrumento,
        String nomeInstrumento
) {
    public LoginResponseDTO(String token, Usuario usuario) {
        this(
                token,
                usuario.getIdUsuario(),
                usuario.getNome(),
                usuario.getTipo_usuario() != null ? usuario.getTipo_usuario().name() : null,
                usuario.getInstrumento() != null ? usuario.getInstrumento().getIdInstrumento() : null,
                usuario.getInstrumento() != null ? usuario.getInstrumento().getNome() : null
        );
    }
}
