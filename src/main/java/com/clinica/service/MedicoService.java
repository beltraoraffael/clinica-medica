package com.clinica.service;

import com.clinica.model.Medico;
import com.clinica.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> findAll() {
        return medicoRepository.findAll();
    }

    public Medico findById(String crm) {
        return medicoRepository.findById(crm);
    }

    public Medico login(String crm, String senha) {
        return medicoRepository.findByCrmAndSenha(crm, senha);
    }

    public void save(Medico medico) {
        if (medicoRepository.findById(medico.getCrm()) != null) {
            medicoRepository.update(medico);
        } else {
            medicoRepository.save(medico);
        }
    }

    public void delete(String crm) {
        medicoRepository.delete(crm);
    }
}