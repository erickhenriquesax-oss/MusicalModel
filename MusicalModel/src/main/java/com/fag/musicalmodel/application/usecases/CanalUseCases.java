package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.canal.Canal;

import java.util.List;

public interface CanalUseCases {

    List<Canal> findBySimuladorId(Long idSimulador, Long idSolicitante, boolean admin);
    Canal updateCanal(Long id, Canal dados, Long idSolicitante, boolean admin);
    Canal renomearCanal(Long id, String nome, Long idSolicitante, boolean admin);
}
