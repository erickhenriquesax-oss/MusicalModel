package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.domain.usuario.UsuarioRequestDTO;
import com.fag.musicalmodel.infrastructure.config.JWTUserData;

public interface UsuarioUseCases {

    public Usuario salveUsuario(UsuarioRequestDTO usuario);
    public Usuario definirInstrumento(Long idUsuario, Long idInstrumento, JWTUserData solicitante);
    public Usuario updateUsuario(Long idUsuario, UsuarioRequestDTO usuario, JWTUserData solicitante);
    public Usuario updateAtivo

}
