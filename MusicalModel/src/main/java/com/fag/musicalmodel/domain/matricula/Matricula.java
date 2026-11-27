package com.fag.musicalmodel.domain.matricula;

import com.fag.musicalmodel.domain.curso.Curso;
import com.fag.musicalmodel.domain.usuario.Usuario;


public class Matricula {

    private Long idMatricula;

    private Usuario usuario;

    private Curso curso;

    private StatusMatricula status;

    public Matricula() {}

    public Matricula(Long idMatricula, Usuario usuario, Curso curso, StatusMatricula status) {
        this.idMatricula = idMatricula;
        this.usuario = usuario;
        this.curso = curso;
        this.status = status;
    }

    public Long getIdMatricula() {
        return idMatricula;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public StatusMatricula getStatus() {
        return status;
    }

    public void setStatus(StatusMatricula status) {
        this.status = status;
    }
}
