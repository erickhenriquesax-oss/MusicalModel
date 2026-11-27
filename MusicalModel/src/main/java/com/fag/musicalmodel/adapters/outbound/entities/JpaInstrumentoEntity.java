package com.fag.musicalmodel.adapters.outbound.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_instrumento")
@Getter
@Setter
public class JpaInstrumentoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInstrumento;

    @Column(length = 50, nullable = false, unique = true)
    private String nome;

    @Column(length = 255, unique = true)
    private String descricao;

    @OneToMany(mappedBy = "instrumento",fetch = FetchType.LAZY)
    private Set<JpaUsuarioEntity> usuario = new HashSet<JpaUsuarioEntity>();

    @OneToMany(mappedBy = "instrumento", fetch = FetchType.LAZY)
    private Set<JpaCursoEntity> curso = new HashSet<JpaCursoEntity>();
}
