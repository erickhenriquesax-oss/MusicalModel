package com.fag.musicalmodel.domain.matricula;

import com.fag.musicalmodel.domain.curso.CursoModel;
import com.fag.musicalmodel.domain.usuario.UsuarioModel;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "tb_matricula")
@Getter @Setter
public class MatriculaModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMatricula;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioModel usuarioModel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso", nullable = false)
    private CursoModel cursoModel;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private StatusMatricula status;




}
