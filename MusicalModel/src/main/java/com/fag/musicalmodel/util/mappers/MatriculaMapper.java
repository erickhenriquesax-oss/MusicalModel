package com.fag.musicalmodel.util.mappers;

import com.fag.musicalmodel.adapters.outbound.entities.JpaMatriculaEntity;
import com.fag.musicalmodel.domain.matricula.Matricula;
import com.fag.musicalmodel.adapters.inbound.dto.matricula.MatriculaResponseDTO;

public final class MatriculaMapper {

    private MatriculaMapper() {
    }

    public static Matricula toDomain(JpaMatriculaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Matricula(
                entity.getIdMatricula(),
                UsuarioMapper.toDomain(entity.getUsuario()),
                CursoMapper.toDomain(entity.getCurso()),
                entity.getStatus()
        );
    }

    public static JpaMatriculaEntity toEntity(Matricula matricula) {
        if (matricula == null) {
            return null;
        }
        JpaMatriculaEntity entity = new JpaMatriculaEntity();
        entity.setIdMatricula(matricula.getIdMatricula());
        entity.setUsuario(UsuarioMapper.toEntity(matricula.getUsuario()));
        entity.setCurso(CursoMapper.toEntity(matricula.getCurso()));
        entity.setStatus(matricula.getStatus());
        return entity;
    }

    public static MatriculaResponseDTO toResponse(Matricula matricula) {
        return new MatriculaResponseDTO(
                matricula.getIdMatricula(),
                matricula.getStatus(),
                matricula.getUsuario().getIdUsuario(),
                matricula.getUsuario().getNome(),
                matricula.getCurso().getIdCurso(),
                matricula.getCurso().getTitulo()
        );
    }
}
