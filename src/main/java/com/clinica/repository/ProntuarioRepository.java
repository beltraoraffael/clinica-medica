package com.clinica.repository;

import com.clinica.model.Prontuario;
import com.clinica.model.Consulta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

@Repository
public class ProntuarioRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ConsultaRepository consultaRepository;

    private RowMapper<Prontuario> rowMapper = new RowMapper<Prontuario>() {
        @Override
        public Prontuario mapRow(ResultSet rs, int rowNum) throws SQLException {
            Prontuario prontuario = new Prontuario();
            prontuario.setCodigo(rs.getInt("codigo"));
            prontuario.setConsultaCodigo(rs.getInt("consulta_codigo"));
            prontuario.setDescricao(rs.getString("descricao"));
            prontuario.setObservacao(rs.getString("observacao"));

            Consulta consulta = consultaRepository.findById(prontuario.getConsultaCodigo());
            prontuario.setConsulta(consulta);

            return prontuario;
        }
    };

    public Prontuario findByConsultaCodigo(int consultaCodigo) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM prontuario WHERE consulta_codigo = ?",
                    rowMapper, consultaCodigo);
        } catch (Exception e) {
            return null;
        }
    }

    // CORRIGIDO: Agora retorna o id gerado para o ProntuarioService associar à receita
    public int save(Prontuario prontuario) {
        String sql = "INSERT INTO prontuario (consulta_codigo, descricao, observacao) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, prontuario.getConsultaCodigo());
            ps.setString(2, prontuario.getDescricao());
            ps.setString(3, prontuario.getObservacao());
            return ps;
        }, keyHolder);

        // Recupera o ID gerado automaticamente pelo banco e retorna como inteiro
        if (keyHolder.getKey() != null) {
            return keyHolder.getKey().intValue();
        }
        
        return 0;
    }
}