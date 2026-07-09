package com.clinica.service;

import com.clinica.model.Prontuario;
import com.clinica.repository.ProntuarioRepository;
import com.clinica.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProntuarioService {

    @Autowired
    private ProntuarioRepository prontuarioRepository;

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private ReceituarioService receituarioService;

    public Prontuario findByConsultaCodigo(int consultaCodigo) {
        return prontuarioRepository.findByConsultaCodigo(consultaCodigo);
    }

    @Transactional
    public void save(Prontuario prontuario, boolean temReceituario) {
        // CORRIGIDO: O método save agora retorna o código gerado pelo AUTO_INCREMENT do MySQL
        int codigoGerado = prontuarioRepository.save(prontuario);
        
        consultaRepository.marcarComoRealizada(prontuario.getConsultaCodigo());

        if (temReceituario && prontuario.getReceituario() != null) {
            // CORRIGIDO: Passa o ID real gerado pelo banco de dados para a receita
            prontuario.getReceituario().setProntuarioCodigo(codigoGerado);
            receituarioService.save(prontuario.getReceituario());
        }
    }
}