package com.clinica.repository;

import com.clinica.model.Medicamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MedicamentoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RowMapper<Medicamento> rowMapper = new RowMapper<Medicamento>() {
        @Override
        public Medicamento mapRow(ResultSet rs, int rowNum) throws SQLException {
            Medicamento medicamento = new Medicamento();
            medicamento.setCodigo(rs.getInt("codigo"));
            medicamento.setNome(rs.getString("nome"));
            medicamento.setDescricao(rs.getString("descricao"));
            medicamento.setDosagemPadrao(rs.getString("dosagem_padrao"));
            return medicamento;
        }
    };

    public List<Medicamento> findAll() {
        return jdbcTemplate.query("SELECT * FROM medicamento", rowMapper);
    }

    public Medicamento findById(int codigo) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM medicamento WHERE codigo = ?", rowMapper, codigo);
        } catch (Exception e) {
            return null;
        }
    }

    public void save(Medicamento medicamento) {
        String sql = "INSERT INTO medicamento (nome, descricao, dosagem_padrao) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, medicamento.getNome(), medicamento.getDescricao(), medicamento.getDosagemPadrao());
    }

    public void update(Medicamento medicamento) {
        String sql = "UPDATE medicamento SET nome = ?, descricao = ?, dosagem_padrao = ? WHERE codigo = ?";
        jdbcTemplate.update(sql, medicamento.getNome(), medicamento.getDescricao(),
                medicamento.getDosagemPadrao(), medicamento.getCodigo());
    }

    public void delete(int codigo) {
        jdbcTemplate.update("DELETE FROM medicamento WHERE codigo = ?", codigo);
    }
}