package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.domain.simulador.SimuladorModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SimuladorRepository extends JpaRepository<SimuladorModel, Long> {

    Optional<SimuladorModel> findByUsuarioModel_IdUsuario(Long idUsuario);
}
