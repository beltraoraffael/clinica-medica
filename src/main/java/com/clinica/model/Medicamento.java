package com.clinica.model;

public class Medicamento {
    private int codigo;
    private String nome;
    private String descricao;
    private String dosagemPadrao;

    // Getters e Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getDosagemPadrao() { return dosagemPadrao; }
    public void setDosagemPadrao(String dosagemPadrao) { this.dosagemPadrao = dosagemPadrao; }
}