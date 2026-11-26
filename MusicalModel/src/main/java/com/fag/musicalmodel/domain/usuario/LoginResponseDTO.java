package com.fag.musicalmodel.domain.usuario;

public record LoginResponseDTO(
        String token,
        Long idUsuario,
        String nome,
        String role,
        Long idInstrumento,
        String nomeInstrumento
) {
    public LoginResponseDTO(String token, UsuarioModel usuario) {
        this(
                token,
                usuario.getIdUsuario(),
                usuario.getNome(),
                usuario.getUserRole() != null ? usuario.getUserRole().name() : null,
                usuario.getInstrumentoModel() != null ? usuario.getInstrumentoModel().getIdInstrumento() : null,
                usuario.getInstrumentoModel() != null ? usuario.getInstrumentoModel().getNome() : null
        );
    }
}
