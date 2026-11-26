package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.domain.tipoUsuario.TipoUsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoUsuarioRepository extends JpaRepository<TipoUsuarioModel, Long> {
}
