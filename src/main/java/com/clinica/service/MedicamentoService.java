package com.clinica.service;

import com.clinica.model.Medicamento;
import com.clinica.repository.MedicamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicamentoService {

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    public List<Medicamento> findAll() {
        return medicamentoRepository.findAll();
    }

    public Medicamento findById(int codigo) {
        return medicamentoRepository.findById(codigo);
    }

    public void save(Medicamento medicamento) {
        if (medicamento.getCodigo() > 0 && medicamentoRepository.findById(medicamento.getCodigo()) != null) {
            medicamentoRepository.update(medicamento);
        } else {
            medicamentoRepository.save(medicamento);
        }
    }

    public void delete(int codigo) {
        medicamentoRepository.delete(codigo);
    }
}