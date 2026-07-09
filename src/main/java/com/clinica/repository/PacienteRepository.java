package com.clinica.repository;

import com.clinica.model.Paciente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PacienteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RowMapper<Paciente> rowMapper = new RowMapper<Paciente>() {
        @Override
        public Paciente mapRow(ResultSet rs, int rowNum) throws SQLException {
            Paciente paciente = new Paciente();
            paciente.setCpf(rs.getString("cpf"));
            paciente.setNome(rs.getString("nome"));
            paciente.setEndereco(rs.getString("endereco"));
            paciente.setContato(rs.getString("contato"));
            paciente.setPlanoSaude(rs.getString("plano_saude"));
            return paciente;
        }
    };

    public List<Paciente> findAll() {
        return jdbcTemplate.query("SELECT * FROM paciente", rowMapper);
    }

    public Paciente findById(String cpf) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM paciente WHERE cpf = ?", rowMapper, cpf);
        } catch (Exception e) {
            return null;
        }
    }

    public void save(Paciente paciente) {
        String sql = "INSERT INTO paciente (cpf, nome, endereco, contato, plano_saude) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, paciente.getCpf(), paciente.getNome(),
                paciente.getEndereco(), paciente.getContato(), paciente.getPlanoSaude());
    }

    public void update(Paciente paciente) {
        String sql = "UPDATE paciente SET nome = ?, endereco = ?, contato = ?, plano_saude = ? WHERE cpf = ?";
        jdbcTemplate.update(sql, paciente.getNome(), paciente.getEndereco(),
                paciente.getContato(), paciente.getPlanoSaude(), paciente.getCpf());
    }

    public void delete(String cpf) {
        jdbcTemplate.update("DELETE FROM paciente WHERE cpf = ?", cpf);
    }
}