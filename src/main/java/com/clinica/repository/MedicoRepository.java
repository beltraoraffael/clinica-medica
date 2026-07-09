package com.clinica.repository;

import com.clinica.model.Medico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MedicoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RowMapper<Medico> rowMapper = new RowMapper<Medico>() {
        @Override
        public Medico mapRow(ResultSet rs, int rowNum) throws SQLException {
            Medico medico = new Medico();
            medico.setCrm(rs.getString("crm"));
            medico.setNome(rs.getString("nome"));
            medico.setEspecialidade(rs.getString("especialidade"));
            medico.setContato(rs.getString("contato"));
            medico.setSenha(rs.getString("senha"));
            return medico;
        }
    };

    public List<Medico> findAll() {
        return jdbcTemplate.query("SELECT * FROM medico", rowMapper);
    }

    public Medico findById(String crm) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM medico WHERE crm = ?", rowMapper, crm);
        } catch (Exception e) {
            return null;
        }
    }

    public Medico findByCrmAndSenha(String crm, String senha) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM medico WHERE crm = ? AND senha = ?", rowMapper, crm, senha);
        } catch (Exception e) {
            return null;
        }
    }

    public void save(Medico medico) {
        String sql = "INSERT INTO medico (crm, nome, especialidade, contato, senha) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, medico.getCrm(), medico.getNome(),
                medico.getEspecialidade(), medico.getContato(), medico.getSenha());
    }

    public void update(Medico medico) {
        String sql = "UPDATE medico SET nome = ?, especialidade = ?, contato = ?, senha = ? WHERE crm = ?";
        jdbcTemplate.update(sql, medico.getNome(), medico.getEspecialidade(),
                medico.getContato(), medico.getSenha(), medico.getCrm());
    }

    public void delete(String crm) {
        jdbcTemplate.update("DELETE FROM medico WHERE crm = ?", crm);
    }
}