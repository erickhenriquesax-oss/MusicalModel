package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.matricula.Matricula;
import com.fag.musicalmodel.domain.matricula.StatusMatricula;

import java.util.List;

public interface MatriculaUseCases {

    List<Matricula> findAll();
    List<Matricula> findByCursoId(Long idCurso);
    List<Matricula> findByUsuarioId(Long idUsuario);
    Matricula saveMatricula(Long idUsuario, Long idCurso);
    Matricula atualizarStatus(Long id, StatusMatricula novoStatus);
    void deleteById(Long id);
}
