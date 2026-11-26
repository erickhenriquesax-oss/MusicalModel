package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.domain.curso.CursoRequestDTO;
import com.fag.musicalmodel.domain.curso.CursoResponseDTO;
import com.fag.musicalmodel.infrastructure.config.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.curso.CursoModel;
import com.fag.musicalmodel.domain.instrumento.InstrumentoModel;
import com.fag.musicalmodel.adapters.outbound.repository.CursoRepository;
import com.fag.musicalmodel.adapters.outbound.repository.InstrumentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final InstrumentoRepository instrumentoRepository;

    public CursoService(CursoRepository cursoRepository, InstrumentoRepository instrumentoRepository) {
        this.cursoRepository = cursoRepository;
        this.instrumentoRepository = instrumentoRepository;
    }

    @Cacheable(value = "cursos")
    @Transactional
    public List<CursoResponseDTO> getAllCursos(){
        return cursoRepository.findAll().stream().map(CursoResponseDTO::new).toList();
    }

    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public CursoResponseDTO saveCurso(CursoRequestDTO cursoRequestDto){
        CursoModel curso = new CursoModel();
        curso.setTitulo(cursoRequestDto.titulo());
        curso.setDescricao(cursoRequestDto.descricao());
        curso.setDuracao(cursoRequestDto.duracao());
        curso.setConteudo(cursoRequestDto.conteudo());
        curso.setAtivo(true);
        curso.setInstrumentoModel(buscarInstrumento(cursoRequestDto.idInstrumento()));

        return new CursoResponseDTO(cursoRepository.save(curso));
    }

    @Caching(evict = {
            @CacheEvict(value = "cursos", allEntries = true),
            @CacheEvict(value = "matriculas", allEntries = true)
    })
    @Transactional
    public CursoResponseDTO updateCurso(Long id, CursoRequestDTO cursoRequestDto){
        CursoModel cursoUpdate = buscarCurso(id);
        cursoUpdate.setTitulo(cursoRequestDto.titulo());
        cursoUpdate.setDescricao(cursoRequestDto.descricao());
        cursoUpdate.setDuracao(cursoRequestDto.duracao());
        cursoUpdate.setConteudo(cursoRequestDto.conteudo());
        cursoUpdate.setInstrumentoModel(buscarInstrumento(cursoRequestDto.idInstrumento()));
        return new CursoResponseDTO(cursoRepository.saveAndFlush(cursoUpdate));
    }

    @CacheEvict(value = "cursos", allEntries = true)
    @Transactional
    public CursoResponseDTO updateAtivo(Long id, boolean ativo){
        CursoModel curso = buscarCurso(id);
        curso.setAtivo(ativo);
        return new CursoResponseDTO(cursoRepository.save(curso));
    }

    @Caching(evict = {
            @CacheEvict(value = "cursos", allEntries = true),
            @CacheEvict(value = "matriculas", allEntries = true)
    })
    @Transactional
    public void deleteCurso(Long id){
        if (!cursoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Curso não encontrado: " + id);
        }
        cursoRepository.deleteById(id);
        cursoRepository.flush();
    }

    private CursoModel buscarCurso(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + id));
    }

    private InstrumentoModel buscarInstrumento(Long idInstrumento) {
        return instrumentoRepository.findById(idInstrumento)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento não encontrado: " + idInstrumento));
    }
}
