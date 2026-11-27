package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.domain.curso.CursoRequestDTO;
import com.fag.musicalmodel.domain.curso.CursoResponseDTO;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.curso.Curso;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.adapters.outbound.repository.JpaCursoRepository;
import com.fag.musicalmodel.adapters.outbound.repository.JpaInstrumentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final JpaCursoRepository jpaCursoRepository;
    private final JpaInstrumentoRepository jpaInstrumentoRepository;

    public CursoService(JpaCursoRepository jpaCursoRepository, JpaInstrumentoRepository jpaInstrumentoRepository) {
        this.jpaCursoRepository = jpaCursoRepository;
        this.jpaInstrumentoRepository = jpaInstrumentoRepository;
    }

    @Cacheable(value = "cursos")
    @Transactional
    public List<CursoResponseDTO> getAllCursos(){
        return jpaCursoRepository.findAll().stream().map(CursoResponseDTO::new).toList();
    }

    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public CursoResponseDTO saveCurso(CursoRequestDTO cursoRequestDto){
        Curso curso = new Curso();
        curso.setTitulo(cursoRequestDto.titulo());
        curso.setDescricao(cursoRequestDto.descricao());
        curso.setDuracao(cursoRequestDto.duracao());
        curso.setConteudo(cursoRequestDto.conteudo());
        curso.setAtivo(true);
        curso.setInstrumento(buscarInstrumento(cursoRequestDto.idInstrumento()));

        return new CursoResponseDTO(jpaCursoRepository.save(curso));
    }

    @Caching(evict = {
            @CacheEvict(value = "cursos", allEntries = true),
            @CacheEvict(value = "matriculas", allEntries = true)
    })
    @Transactional
    public CursoResponseDTO updateCurso(Long id, CursoRequestDTO cursoRequestDto){
        Curso cursoUpdate = buscarCurso(id);
        cursoUpdate.setTitulo(cursoRequestDto.titulo());
        cursoUpdate.setDescricao(cursoRequestDto.descricao());
        cursoUpdate.setDuracao(cursoRequestDto.duracao());
        cursoUpdate.setConteudo(cursoRequestDto.conteudo());
        cursoUpdate.setInstrumento(buscarInstrumento(cursoRequestDto.idInstrumento()));
        return new CursoResponseDTO(jpaCursoRepository.saveAndFlush(cursoUpdate));
    }

    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public CursoResponseDTO updateAtivo(Long id, boolean ativo){
        Curso curso = buscarCurso(id);
        curso.setAtivo(ativo);
        return new CursoResponseDTO(jpaCursoRepository.save(curso));
    }

    @Caching(evict = {
            @CacheEvict(value = "cursos", allEntries = true),
            @CacheEvict(value = "matriculas", allEntries = true)
    })
    @Transactional
    public void deleteCurso(Long id){
        if (!jpaCursoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Curso não encontrado: " + id);
        }
        jpaCursoRepository.deleteById(id);
        jpaCursoRepository.flush();
    }

    private Curso buscarCurso(Long id) {
        return jpaCursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + id));
    }

    private Instrumento buscarInstrumento(Long idInstrumento) {
        return jpaInstrumentoRepository.findById(idInstrumento)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento não encontrado: " + idInstrumento));
    }
}
