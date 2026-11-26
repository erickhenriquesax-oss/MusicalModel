package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.domain.usuario.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {

    Optional<UserDetails> findUserByEmail(String username);

    boolean existsByIdUsuarioAndAtivoTrue(Long idUsuario);

}
