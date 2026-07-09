package com.clinica.model;

import java.util.List;

public class Receituario {
    private int codigo;
    private int prontuarioCodigo;
    private String observacao;
    private List<ItemReceituario> itens;

    // Getters e Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public int getProntuarioCodigo() { return prontuarioCodigo; }
    public void setProntuarioCodigo(int prontuarioCodigo) { this.prontuarioCodigo = prontuarioCodigo; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
    public List<ItemReceituario> getItens() { return itens; }
    public void setItens(List<ItemReceituario> itens) { this.itens = itens; }
}