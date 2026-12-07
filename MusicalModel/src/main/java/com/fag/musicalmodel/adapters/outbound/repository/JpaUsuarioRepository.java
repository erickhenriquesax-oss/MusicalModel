package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.adapters.outbound.entities.JpaUsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface JpaUsuarioRepository extends JpaRepository<JpaUsuarioEntity, Long> {

    Optional<UserDetails> findUserByEmail(String username);

    Optional<JpaUsuarioEntity> findByEmail(String email);

    boolean existsByIdUsuarioAndAtivoTrue(Long idUsuario);


}
