package com.clinica.service;

import com.clinica.model.Consulta;
import com.clinica.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    public List<Consulta> findAll() {
        return consultaRepository.findAll();
    }

    public List<Consulta> findNaoRealizadasByMedico(String crm) {
        return consultaRepository.findNaoRealizadasByMedico(crm);
    }

    public List<Consulta> findRealizadasByMedico(String crm) {
        return consultaRepository.findRealizadasByMedico(crm);
    }

    public Consulta findById(int codigo) {
        return consultaRepository.findById(codigo);
    }

    public void save(Consulta consulta) {
        consulta.setRealizada(false);
        consultaRepository.save(consulta);
    }

    public void marcarComoRealizada(int codigo) {
        consultaRepository.marcarComoRealizada(codigo);
    }
}