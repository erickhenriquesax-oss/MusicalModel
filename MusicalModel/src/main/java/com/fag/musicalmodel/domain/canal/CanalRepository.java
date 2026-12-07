package com.fag.musicalmodel.domain.canal;

import java.util.List;
import java.util.Optional;

public interface CanalRepository {
    Optional<Canal> findById(Long id);
    List<Canal> findBySimuladorId(Long idSimulador);
    Canal save(Canal canal);
    Optional<Long> findIdUsuarioDono(Long idCanal);
}
