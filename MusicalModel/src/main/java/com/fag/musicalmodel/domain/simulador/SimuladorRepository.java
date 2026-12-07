package com.fag.musicalmodel.domain.simulador;

import java.util.List;
import java.util.Optional;

public interface SimuladorRepository {
    Simulador save(Simulador simulador);
    Optional<Simulador> findById(Long id);
    Optional<Simulador> findByUsuarioId(Long idUsuario);
    List<Simulador> findAll();
    void delete(Long id);
}
