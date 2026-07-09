package com.clinica.model;

public class Prontuario {
    private int codigo;
    private int consultaCodigo;
    private String descricao;
    private String observacao;
    private Consulta consulta;
    private Receituario receituario;

    // Getters e Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public int getConsultaCodigo() { return consultaCodigo; }
    public void setConsultaCodigo(int consultaCodigo) { this.consultaCodigo = consultaCodigo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
    public Consulta getConsulta() { return consulta; }
    public void setConsulta(Consulta consulta) { this.consulta = consulta; }
    public Receituario getReceituario() { return receituario; }
    public void setReceituario(Receituario receituario) { this.receituario = receituario; }
}