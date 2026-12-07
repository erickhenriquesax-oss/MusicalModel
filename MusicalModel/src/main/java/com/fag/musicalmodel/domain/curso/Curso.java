package com.fag.musicalmodel.domain.curso;


import com.fag.musicalmodel.domain.instrumento.Instrumento;

import java.io.Serializable;

public class Curso implements Serializable {

    private Long idCurso;

    private String titulo;

    private String descricao;

    private Instrumento instrumento;

    private int duracao;

    private String conteudo;

    private boolean ativo;

    public Curso() {
    }

    public Curso(Long idCurso, String titulo, String descricao, Instrumento instrumento, int duracao, String conteudo, boolean ativo) {
        this.idCurso = idCurso;
        this.titulo = titulo;
        this.descricao = descricao;
        this.instrumento = instrumento;
        this.duracao = duracao;
        this.conteudo = conteudo;
        this.ativo = ativo;
    }

    public Long getIdCurso() {
        return idCurso;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Instrumento getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(Instrumento instrumento) {
        this.instrumento = instrumento;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
