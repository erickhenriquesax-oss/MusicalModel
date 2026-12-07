package com.fag.musicalmodel.adapters.inbound.dto.usuario;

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
}
