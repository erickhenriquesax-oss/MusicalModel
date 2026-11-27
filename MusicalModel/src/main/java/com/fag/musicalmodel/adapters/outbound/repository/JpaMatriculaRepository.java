package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.adapters.outbound.entities.JpaMatriculaEntity;
import com.fag.musicalmodel.domain.matricula.StatusMatricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaMatriculaRepository extends JpaRepository<JpaMatriculaEntity, Long> {
    List<JpaMatriculaEntity> findByUsuario_IdUsuario(Long idUsuario);
    List<JpaMatriculaEntity> findByCurso_IdCurso(Long idCurso);

    boolean existsByUsuario_IdUsuarioAndCurso_IdCursoAndStatus(Long idUsuario, Long idCurso, StatusMatricula status);

    boolean existsByUsuario_IdUsuarioAndCurso_IdCursoAndStatusAndIdMatriculaNot(Long idUsuario, Long idCurso, StatusMatricula status, Long idMatricula);
}
