package com.fag.musicalmodel.domain.usuario;

public record UsuarioResponseDTO(
        Long idUsuario,
        String nome,
        String email,
        String cpf,
        boolean ativo,
        boolean assinatura,
        int horasEstudadas,
        String cep,
        String endereco,
        Long numero,
        String complemento,
        String telefone,
        Long idTipoUsuario,
        String tipoUsuarioDescricao,
        Long idInstrumento,
        String instrumentoNome
) {
    public UsuarioResponseDTO(UsuarioModel usuario) {
        this(
                usuario.getIdUsuario(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getCpf(),
                usuario.isAtivo(),
                usuario.isAssinatura(),
                usuario.getHoras_estudadas(),
                usuario.getCep(),
                usuario.getEndereco(),
                usuario.getNumero(),
                usuario.getComplemento(),
                usuario.getTelefone(),
                usuario.getTipo_usuario() != null ? usuario.getTipo_usuario().getIdTipoUsuario() : null,
                usuario.getTipo_usuario() != null ? usuario.getTipo_usuario().getDescricao() : null,
                usuario.getInstrumentoModel() != null ? usuario.getInstrumentoModel().getIdInstrumento() : null,
                usuario.getInstrumentoModel() != null ? usuario.getInstrumentoModel().getNome() : null
        );
    }
}
