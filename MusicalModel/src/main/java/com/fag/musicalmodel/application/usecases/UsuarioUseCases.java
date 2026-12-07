package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.usuario.Usuario;

import java.util.List;

public interface UsuarioUseCases {

    List<Usuario> findAll();
    Usuario findById(Long id);
    Usuario saveUsuario(Usuario usuario);
    Usuario definirInstrumento(Long idUsuario, Long idInstrumento, Long idSolicitante, boolean admin);
    Usuario updateUsuario(Long id, Usuario dados, Long idTipoUsuario, boolean admin);
    Usuario updateAtivo(Long id, Boolean ativo);
    Usuario updateAssinatura(Long id, Boolean assinatura);
    void deleteById(Long id);
    Usuario findByEmail(String email);
}
