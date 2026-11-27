package com.fag.musicalmodel.domain.instrumento;

public class Instrumento {


    private Long idInstrumento;

    private String nome;

    private String descricao;

    public Instrumento() {}

    public Instrumento(Long idInstrumento, String nome, String descricao) {
        this.idInstrumento = idInstrumento;
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getIdInstrumento() {
        return idInstrumento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
