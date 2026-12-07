package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.curso.Curso;

import java.util.List;

public interface CursoUseCases {

    List<Curso> findAll(boolean admin);
    Curso saveCurso(Curso curso);
    Curso updateCurso(Long id, Curso dados);
    Curso updateAtivo(Long id, boolean ativo);
    void deleteById(Long id);
}
