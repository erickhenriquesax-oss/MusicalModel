package com.fag.musicalmodel.util.mappers;

import com.fag.musicalmodel.adapters.outbound.entities.JpaInstrumentoEntity;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.adapters.inbound.dto.instrumento.InstrumentoRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.instrumento.InstrumentoResponseDTO;

public final class InstrumentoMapper {

    private InstrumentoMapper() {
    }

    public static Instrumento toDomain(JpaInstrumentoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Instrumento(entity.getIdInstrumento(), entity.getNome(), entity.getDescricao());
    }

    public static JpaInstrumentoEntity toEntity(Instrumento instrumento) {
        if (instrumento == null) {
            return null;
        }
        JpaInstrumentoEntity entity = new JpaInstrumentoEntity();
        entity.setIdInstrumento(instrumento.getIdInstrumento());
        entity.setNome(instrumento.getNome());
        entity.setDescricao(instrumento.getDescricao());
        return entity;
    }

    public static Instrumento toDomain(InstrumentoRequestDTO request) {
        return new Instrumento(null, request.nome(), request.descricao());
    }

    public static InstrumentoResponseDTO toResponse(Instrumento instrumento) {
        return new InstrumentoResponseDTO(
                instrumento.getIdInstrumento(),
                instrumento.getNome(),
                instrumento.getDescricao()
        );
    }
}
