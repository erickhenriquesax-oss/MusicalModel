package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.adapters.outbound.entities.JpaSimuladorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaSimuladorRepository extends JpaRepository<JpaSimuladorEntity, Long> {

    Optional<JpaSimuladorEntity> findByUsuario_IdUsuario(Long idUsuario);
}
