package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.usuario.Usuario;

import java.util.List;

public interface UsuarioUseCases {

    List<Usuario> findAll();
    Usuario findById(Long id, Long idSolicitante, boolean admin);
    Usuario saveUsuario(Usuario usuario, Long idInstrumento);
    Usuario definirInstrumento(Long idUsuario, Long idInstrumento, Long idSolicitante, boolean admin);
    Usuario updateUsuario(Long id, Usuario dados, Long idInstrumento, Long idTipoUsuario, Long idSolicitante, boolean admin);
    Usuario updateAtivo(Long id, Boolean ativo);
    Usuario updateAssinatura(Long id, Boolean assinatura, Long idSolicitante, boolean admin);
    void deleteById(Long id);
    Usuario findByEmail(String email);
}
