package com.clinica.repository;

import com.clinica.model.Consulta;
import com.clinica.model.Paciente;
import com.clinica.model.Medico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class ConsultaRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    private RowMapper<Consulta> rowMapper = new RowMapper<Consulta>() {
        @Override
        public Consulta mapRow(ResultSet rs, int rowNum) throws SQLException {
            Consulta consulta = new Consulta();
            consulta.setCodigo(rs.getInt("codigo"));
            consulta.setPacienteCpf(rs.getString("paciente_cpf"));
            consulta.setMedicoCrm(rs.getString("medico_crm"));
            consulta.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
            if (rs.getTimestamp("data_hora_volta") != null) {
                consulta.setDataHoraVolta(rs.getTimestamp("data_hora_volta").toLocalDateTime());
            }
            consulta.setObservacao(rs.getString("observacao"));
            consulta.setRealizada(rs.getBoolean("realizada"));

            Paciente paciente = pacienteRepository.findById(consulta.getPacienteCpf());
            Medico medico = medicoRepository.findById(consulta.getMedicoCrm());
            consulta.setPaciente(paciente);
            consulta.setMedico(medico);

            return consulta;
        }
    };

    public List<Consulta> findAll() {
        return jdbcTemplate.query("SELECT * FROM consulta ORDER BY data_hora DESC", rowMapper);
    }

    public List<Consulta> findNaoRealizadasByMedico(String crm) {
        return jdbcTemplate.query("SELECT * FROM consulta WHERE medico_crm = ? AND realizada = false ORDER BY data_hora ASC",
                rowMapper, crm);
    }

    public List<Consulta> findRealizadasByMedico(String crm) {
        return jdbcTemplate.query("SELECT * FROM consulta WHERE medico_crm = ? AND realizada = true ORDER BY data_hora DESC",
                rowMapper, crm);
    }

    public Consulta findById(int codigo) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM consulta WHERE codigo = ?", rowMapper, codigo);
        } catch (Exception e) {
            return null;
        }
    }

    public void save(Consulta consulta) {
        String sql = "INSERT INTO consulta (paciente_cpf, medico_crm, data_hora, data_hora_volta, observacao, realizada) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, consulta.getPacienteCpf(), consulta.getMedicoCrm(),
                consulta.getDataHora(), consulta.getDataHoraVolta(), consulta.getObservacao(),
                consulta.isRealizada());
    }

    public void update(Consulta consulta) {
        String sql = "UPDATE consulta SET paciente_cpf = ?, medico_crm = ?, data_hora = ?, " +
                "data_hora_volta = ?, observacao = ?, realizada = ? WHERE codigo = ?";
        jdbcTemplate.update(sql, consulta.getPacienteCpf(), consulta.getMedicoCrm(),
                consulta.getDataHora(), consulta.getDataHoraVolta(), consulta.getObservacao(),
                consulta.isRealizada(), consulta.getCodigo());
    }

    public void marcarComoRealizada(int codigo) {
        jdbcTemplate.update("UPDATE consulta SET realizada = true WHERE codigo = ?", codigo);
    }
}