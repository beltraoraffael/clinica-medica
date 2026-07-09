package com.clinica.model;

public class Medico {
    private String crm;
    private String nome;
    private String especialidade;
    private String contato;
    private String senha;

    // Getters e Setters
    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getContato() { return contato; }
    public void setContato(String contato) { this.contato = contato; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}