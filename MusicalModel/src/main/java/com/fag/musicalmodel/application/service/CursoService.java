package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.CursoUseCases;
import com.fag.musicalmodel.domain.curso.Curso;
import com.fag.musicalmodel.domain.curso.CursoRepository;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.instrumento.InstrumentoRepository;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoService implements CursoUseCases {

    private final CursoRepository cursoRepository;
    private final InstrumentoRepository instrumentoRepository;

    public CursoService(CursoRepository cursoRepository, InstrumentoRepository instrumentoRepository) {
        this.cursoRepository = cursoRepository;
        this.instrumentoRepository = instrumentoRepository;
    }

    @Override
    @Cacheable(value = "cursos", key = "#admin")
    @Transactional(readOnly = true)
    public List<Curso> findAll(boolean admin) {
        List<Curso> cursos = cursoRepository.findAll();
        if (admin) {
            return cursos;
        }
        return cursos.stream().filter(Curso::isAtivo).toList();
    }

    @Override
    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public Curso saveCurso(Curso curso) {
        curso.setAtivo(true);
        curso.setInstrumento(buscarInstrumento(curso.getInstrumento().getIdInstrumento()));
        return cursoRepository.save(curso);
    }

    @Override
    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public Curso updateCurso(Long id, Curso dados) {
        Curso curso = buscarCurso(id);
        curso.setTitulo(dados.getTitulo());
        curso.setDescricao(dados.getDescricao());
        curso.setDuracao(dados.getDuracao());
        curso.setConteudo(dados.getConteudo());
        curso.setInstrumento(buscarInstrumento(dados.getInstrumento().getIdInstrumento()));
        return cursoRepository.save(curso);
    }

    @Override
    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public Curso updateAtivo(Long id, boolean ativo) {
        Curso curso = buscarCurso(id);
        curso.setAtivo(ativo);
        return cursoRepository.save(curso);
    }

    @Override
    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public void deleteById(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Curso não encontrado: " + id);
        }
        cursoRepository.deleteById(id);
    }

    private Curso buscarCurso(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + id));
    }

    private Instrumento buscarInstrumento(Long idInstrumento) {
        return instrumentoRepository.findById(idInstrumento)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento não encontrado: " + idInstrumento));
    }
}
