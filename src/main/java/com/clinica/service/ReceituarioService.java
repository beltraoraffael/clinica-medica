package com.clinica.service;

import com.clinica.model.Receituario;
import com.clinica.repository.ReceituarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReceituarioService {

    @Autowired
    private ReceituarioRepository receituarioRepository;

    public Receituario findByProntuarioCodigo(int prontuarioCodigo) {
        return receituarioRepository.findByProntuarioCodigo(prontuarioCodigo);
    }

    public void save(Receituario receituario) {
        receituarioRepository.save(receituario);
    }
}