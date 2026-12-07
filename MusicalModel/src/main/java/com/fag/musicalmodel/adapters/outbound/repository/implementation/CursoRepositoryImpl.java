package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaCursoEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaCursoRepository;
import com.fag.musicalmodel.domain.curso.Curso;
import com.fag.musicalmodel.domain.curso.CursoRepository;
import com.fag.musicalmodel.util.mappers.CursoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CursoRepositoryImpl implements CursoRepository {

    @Autowired
    private JpaCursoRepository jpaCursoRepository;

    @Override
    public List<Curso> findAll() {
        return jpaCursoRepository.findAll().stream().map(CursoMapper::toDomain).toList();
    }

    @Override
    public Optional<Curso> findById(Long id) {
        return jpaCursoRepository.findById(id).map(CursoMapper::toDomain);
    }

    @Override
    public Curso save(Curso curso) {
        JpaCursoEntity cursoEntity = CursoMapper.toEntity(curso);
        return CursoMapper.toDomain(jpaCursoRepository.saveAndFlush(cursoEntity));
    }

    @Override
    public boolean existsById(Long id) {
        return jpaCursoRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaCursoRepository.deleteById(id);
        jpaCursoRepository.flush();
    }
}
