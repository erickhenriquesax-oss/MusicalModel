package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.domain.instrumento.InstrumentoRequestDTO;
import com.fag.musicalmodel.domain.instrumento.InstrumentoResponseDTO;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.adapters.outbound.repository.JpaInstrumentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class InstrumentoService {

    private final JpaInstrumentoRepository jpaInstrumentoRepository;

    public InstrumentoService(JpaInstrumentoRepository jpaInstrumentoRepository) {
        this.jpaInstrumentoRepository = jpaInstrumentoRepository;
    }

    @Cacheable(value = "instrumentos")
    @Transactional
    public List<InstrumentoResponseDTO> getAllInstrumentos(){
        return jpaInstrumentoRepository.findAll().stream().map(InstrumentoResponseDTO::new).toList();
    }


    @CacheEvict(value = "instrumentos", allEntries = true)
    @Transactional
    public InstrumentoResponseDTO saveInstrumento(InstrumentoRequestDTO instrumentoRequestDto){
        Instrumento instrumento = new Instrumento();
        instrumento.setNome(instrumentoRequestDto.nome().trim().toLowerCase(Locale.ROOT));
        instrumento.setDescricao(instrumentoRequestDto.descricao());

        return new InstrumentoResponseDTO(jpaInstrumentoRepository.save(instrumento));
    }

    @CacheEvict(value = "instrumentos", allEntries = true)
    @Transactional
    public void deleteInstrumento(Long id){
        if (!jpaInstrumentoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Instrumento não encontrado: " + id);
        }
        jpaInstrumentoRepository.deleteById(id);
        jpaInstrumentoRepository.flush();
    }
}
