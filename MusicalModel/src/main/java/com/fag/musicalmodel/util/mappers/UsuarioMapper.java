package com.fag.musicalmodel.util.mappers;

import com.fag.musicalmodel.adapters.outbound.entities.JpaTipoUsuarioEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaUsuarioEntity;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import com.fag.musicalmodel.adapters.inbound.dto.usuario.LoginResponseDTO;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.adapters.inbound.dto.usuario.UsuarioRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.usuario.UsuarioResponseDTO;

public final class UsuarioMapper {

    private UsuarioMapper() {
    }

    public static Usuario toDomain(JpaUsuarioEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Usuario(
                entity.getIdUsuario(),
                entity.getNome(),
                entity.getEmail(),
                entity.getCpf(),
                entity.getSenha(),
                entity.isAtivo(),
                entity.getCep(),
                entity.getEndereco(),
                entity.getNumero(),
                entity.getComplemento(),
                entity.getTelefone(),
                entity.isAssinatura(),
                entity.getHoras_estudadas(),
                entity.getUserRole(),
                InstrumentoMapper.toDomain(entity.getInstrumento())
        );
    }

    public static JpaUsuarioEntity toEntity(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        JpaUsuarioEntity entity = new JpaUsuarioEntity();
        entity.setIdUsuario(usuario.getIdUsuario());
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setSenha(usuario.getSenha());
        entity.setCpf(usuario.getCpf());
        entity.setAtivo(usuario.isAtivo());
        entity.setCep(usuario.getCep());
        entity.setEndereco(usuario.getEndereco());
        entity.setNumero(usuario.getNumero());
        entity.setComplemento(usuario.getComplemento());
        entity.setTelefone(usuario.getTelefone());
        entity.setAssinatura(usuario.isAssinatura());
        entity.setHoras_estudadas(usuario.getHorasEstudadas());
        entity.setTipo_usuario(toTipoUsuarioEntity(usuario.getTipoUsuario()));
        entity.setInstrumento(InstrumentoMapper.toEntity(usuario.getInstrumento()));
        return entity;
    }

    public static Usuario toDomain(UsuarioRequestDTO request) {
        Instrumento instrumento = request.idInstrumento() != null
                ? new Instrumento(request.idInstrumento(), null, null)
                : null;
        return new Usuario(
                null,
                request.nome(),
                request.email(),
                request.cpf(),
                request.senha(),
                true,
                request.cep(),
                request.endereco(),
                request.numero(),
                request.complemento(),
                request.telefone(),
                false,
                0,
                null,
                instrumento
        );
    }

    public static UsuarioResponseDTO toResponse(Usuario usuario) {
        UserRole role = usuario.getTipoUsuario();
        Instrumento instrumento = usuario.getInstrumento();
        return new UsuarioResponseDTO(
                usuario.getIdUsuario(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getCpf(),
                usuario.isAtivo(),
                usuario.isAssinatura(),
                usuario.getHorasEstudadas(),
                usuario.getCep(),
                usuario.getEndereco(),
                usuario.getNumero(),
                usuario.getComplemento(),
                usuario.getTelefone(),
                role != null ? role.getCodigo() : null,
                role != null ? role.name() : null,
                instrumento != null ? instrumento.getIdInstrumento() : null,
                instrumento != null ? instrumento.getNome() : null
        );
    }

    public static LoginResponseDTO toLoginResponse(String token, Usuario usuario) {
        UserRole role = usuario.getTipoUsuario();
        Instrumento instrumento = usuario.getInstrumento();
        return new LoginResponseDTO(
                token,
                usuario.getIdUsuario(),
                usuario.getNome(),
                role != null ? role.name() : null,
                instrumento != null ? instrumento.getIdInstrumento() : null,
                instrumento != null ? instrumento.getNome() : null
        );
    }

    private static JpaTipoUsuarioEntity toTipoUsuarioEntity(UserRole role) {
        if (role == null) {
            return null;
        }
        JpaTipoUsuarioEntity entity = new JpaTipoUsuarioEntity();
        entity.setIdTipoUsuario(role.getCodigo());
        entity.setDescricao(role.name());
        return entity;
    }
}
