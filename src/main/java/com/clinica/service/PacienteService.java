package com.clinica.service;

import com.clinica.model.Paciente;
import com.clinica.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> findAll() {
        return pacienteRepository.findAll();
    }

    public Paciente findById(String cpf) {
        return pacienteRepository.findById(cpf);
    }

    public void save(Paciente paciente) {
        if (pacienteRepository.findById(paciente.getCpf()) != null) {
            pacienteRepository.update(paciente);
        } else {
            pacienteRepository.save(paciente);
        }
    }

    public void delete(String cpf) {
        pacienteRepository.delete(cpf);
    }
}