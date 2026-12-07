package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.matricula.Matricula;
import com.fag.musicalmodel.domain.matricula.StatusMatricula;

import java.util.List;

public interface MatriculaUseCases {

    List<Matricula> findAll();
    List<Matricula> findByCursoId(Long idCurso);
    List<Matricula> findByUsuarioId(Long idUsuario, Long idSolicitante, boolean admin);
    Matricula saveMatricula(Long idUsuario, Long idCurso, Long idSolicitante, boolean admin);
    Matricula atualizarStatus(Long id, StatusMatricula novoStatus, Long idSolicitante, boolean admin);
    void deleteById(Long id);
}
