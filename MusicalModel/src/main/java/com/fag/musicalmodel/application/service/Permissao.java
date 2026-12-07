package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.infrastructure.exception.BusinessException;

final class Permissao {

    private Permissao() {
    }

    static void exigirDono(Long idDono, Long idSolicitante, boolean admin, String mensagem) {
        if (!admin && (idDono == null || !idDono.equals(idSolicitante))) {
            throw BusinessException.proibido(mensagem);
        }
    }
}
