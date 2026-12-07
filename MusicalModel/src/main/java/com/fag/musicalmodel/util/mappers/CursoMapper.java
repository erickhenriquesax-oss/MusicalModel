package com.fag.musicalmodel.util.mappers;

import com.fag.musicalmodel.adapters.outbound.entities.JpaCursoEntity;
import com.fag.musicalmodel.domain.curso.Curso;
import com.fag.musicalmodel.adapters.inbound.dto.curso.CursoRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.curso.CursoResponseDTO;
import com.fag.musicalmodel.domain.instrumento.Instrumento;

public final class CursoMapper {

    private CursoMapper() {
    }

    public static Curso toDomain(JpaCursoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Curso(
                entity.getIdCurso(),
                entity.getTitulo(),
                entity.getDescricao(),
                InstrumentoMapper.toDomain(entity.getInstrumento()),
                entity.getDuracao(),
                entity.getConteudo(),
                entity.isAtivo()
        );
    }

    public static JpaCursoEntity toEntity(Curso curso) {
        if (curso == null) {
            return null;
        }
        JpaCursoEntity entity = new JpaCursoEntity();
        entity.setIdCurso(curso.getIdCurso());
        entity.setTitulo(curso.getTitulo());
        entity.setDescricao(curso.getDescricao());
        entity.setInstrumento(InstrumentoMapper.toEntity(curso.getInstrumento()));
        entity.setDuracao(curso.getDuracao());
        entity.setConteudo(curso.getConteudo());
        entity.setAtivo(curso.isAtivo());
        return entity;
    }

    public static Curso toDomain(CursoRequestDTO request) {
        Instrumento instrumento = request.idInstrumento() != null
                ? new Instrumento(request.idInstrumento(), null, null)
                : null;
        return new Curso(
                null,
                request.titulo(),
                request.descricao(),
                instrumento,
                request.duracao(),
                request.conteudo(),
                true
        );
    }

    public static CursoResponseDTO toResponse(Curso curso) {
        Instrumento instrumento = curso.getInstrumento();
        return new CursoResponseDTO(
                curso.getIdCurso(),
                curso.getTitulo(),
                curso.getDescricao(),
                curso.getDuracao(),
                curso.getConteudo(),
                curso.isAtivo(),
                instrumento != null ? instrumento.getIdInstrumento() : null,
                instrumento != null ? instrumento.getNome() : null
        );
    }
}
