package com.fag.musicalmodel.adapters.outbound.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_curso")
@Getter
@Setter
public class JpaCursoEntity implements Serializable {
    private static final long serialVersionUID = 1L;


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCurso;

    @Column(length = 70, nullable = false,  unique = true)
    private String titulo;

    @Column(length = 100, nullable = false)
    private String descricao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_instrumento")
    private JpaInstrumentoEntity instrumento;

    @Column(length = 3, nullable = false)
    private int duracao;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String conteudo;

    @Column
    private boolean ativo;

    @OneToMany(mappedBy = "curso", fetch = FetchType.LAZY)
    private Set<JpaMatriculaEntity> matricula = new HashSet<>();


}
