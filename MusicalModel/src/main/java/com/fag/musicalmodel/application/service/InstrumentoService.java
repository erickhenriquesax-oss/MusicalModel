package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.InstrumentoUseCases;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.instrumento.InstrumentoRepository;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class InstrumentoService implements InstrumentoUseCases {

    private final InstrumentoRepository instrumentoRepository;

    public InstrumentoService(InstrumentoRepository instrumentoRepository) {
        this.instrumentoRepository = instrumentoRepository;
    }

    @Override
    @Cacheable(value = "instrumentos")
    @Transactional(readOnly = true)
    public List<Instrumento> findAll(){
        return instrumentoRepository.findAll();
    }

    @Override
    @CacheEvict(value = "instrumentos", allEntries = true)
    @Transactional
    public Instrumento saveInstrumento(Instrumento instrumento){
        instrumento.setNome(instrumento.getNome().trim().toLowerCase(Locale.ROOT));
        return instrumentoRepository.save(instrumento);
    }

    @Override
    @Transactional(readOnly = true)
    public Instrumento findById(Long id) {
        return instrumentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento não encontrado: " + id));
    }

    @Override
    @CacheEvict(value = "instrumentos", allEntries = true)
    @Transactional
    public void deleteInstrumento(Long id){
        findById(id);
        instrumentoRepository.deleteById(id);
    }
}
