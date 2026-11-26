package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.domain.instrumento.InstrumentoRequestDTO;
import com.fag.musicalmodel.domain.instrumento.InstrumentoResponseDTO;
import com.fag.musicalmodel.infrastructure.config.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.instrumento.InstrumentoModel;
import com.fag.musicalmodel.adapters.outbound.repository.InstrumentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class InstrumentoService {

    private final InstrumentoRepository instrumentoRepository;

    public InstrumentoService(InstrumentoRepository instrumentoRepository) {
        this.instrumentoRepository = instrumentoRepository;
    }

    @Cacheable(value = "instrumentos")
    @Transactional
    public List<InstrumentoResponseDTO> getAllInstrumentos(){
        return instrumentoRepository.findAll().stream().map(InstrumentoResponseDTO::new).toList();
    }


    @CacheEvict(value = "instrumentos", allEntries = true)
    @Transactional
    public InstrumentoResponseDTO saveInstrumento(InstrumentoRequestDTO instrumentoRequestDto){
        InstrumentoModel instrumento = new InstrumentoModel();
        instrumento.setNome(instrumentoRequestDto.nome().trim().toLowerCase(Locale.ROOT));
        instrumento.setDescricao(instrumentoRequestDto.descricao());

        return new InstrumentoResponseDTO(instrumentoRepository.save(instrumento));
    }

    @CacheEvict(value = "instrumentos", allEntries = true)
    @Transactional
    public void deleteInstrumento(Long id){
        if (!instrumentoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Instrumento não encontrado: " + id);
        }
        instrumentoRepository.deleteById(id);
        instrumentoRepository.flush();
    }
}
