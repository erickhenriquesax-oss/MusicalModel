package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.canal.Canal;

import java.util.List;

public interface CanalUseCases {

    List<Canal> findBySimuladorId(Long idSimulador);
    Canal updateCanal(Long id, Canal dados);
    Canal renomearCanal(Long id, String nome);
}
