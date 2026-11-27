package com.fag.musicalmodel.adapters.outbound.entities;

import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_tipo_usuario")
@Getter
@Setter
public class JpaTipoUsuarioEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTipoUsuario;

    @Column(length = 50, nullable = false, unique = true)
    private String descricao;

    @OneToMany(mappedBy = "tipo_usuario", fetch = FetchType.LAZY)
    private Set<JpaUsuarioEntity> usuario = new HashSet<JpaUsuarioEntity>();

    public UserRole toUserRole() {
        return UserRole.fromCodigo(this.idTipoUsuario);
    }
}