package com.clinica.model;

import java.time.LocalDateTime;

public class Consulta {
    private int codigo;
    private String pacienteCpf;
    private String medicoCrm;
    private LocalDateTime dataHora;
    private LocalDateTime dataHoraVolta;
    private String observacao;
    private boolean realizada;
    private Paciente paciente;
    private Medico medico;

    // Getters e Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public String getPacienteCpf() { return pacienteCpf; }
    public void setPacienteCpf(String pacienteCpf) { this.pacienteCpf = pacienteCpf; }
    public String getMedicoCrm() { return medicoCrm; }
    public void setMedicoCrm(String medicoCrm) { this.medicoCrm = medicoCrm; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public LocalDateTime getDataHoraVolta() { return dataHoraVolta; }
    public void setDataHoraVolta(LocalDateTime dataHoraVolta) { this.dataHoraVolta = dataHoraVolta; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
    public boolean isRealizada() { return realizada; }
    public void setRealizada(boolean realizada) { this.realizada = realizada; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }
}