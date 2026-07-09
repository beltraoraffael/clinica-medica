package com.clinica.repository;

import com.clinica.model.Receituario;
import com.clinica.model.ItemReceituario;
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
import java.util.List;

@Repository
public class ReceituarioRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ItemReceituarioRepository itemReceituarioRepository;

    private RowMapper<Receituario> rowMapper = new RowMapper<Receituario>() {
        @Override
        public Receituario mapRow(ResultSet rs, int rowNum) throws SQLException {
            Receituario receituario = new Receituario();
            receituario.setCodigo(rs.getInt("codigo"));
            receituario.setProntuarioCodigo(rs.getInt("prontuario_codigo"));
            receituario.setObservacao(rs.getString("observacao"));

            List<ItemReceituario> itens = itemReceituarioRepository.findByReceituarioCodigo(receituario.getCodigo());
            receituario.setItens(itens);

            return receituario;
        }
    };

    public Receituario findByProntuarioCodigo(int prontuarioCodigo) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM receituario WHERE prontuario_codigo = ?",
                    rowMapper, prontuarioCodigo);
        } catch (Exception e) {
            return null;
        }
    }

    // CORRIGIDO: Captura o id auto-incrementado antes de salvar os itens filhos
    public void save(Receituario receituario) {
        String sql = "INSERT INTO receituario (prontuario_codigo, observacao) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, receituario.getProntuarioCodigo());
            ps.setString(2, receituario.getObservacao());
            return ps;
        }, keyHolder);

        // Recupera o ID gerado pelo banco de dados
        int codigoReceituarioGerado = 0;
        if (keyHolder.getKey() != null) {
            codigoReceituarioGerado = keyHolder.getKey().intValue();
        }

        // Salva os itens vinculando-os ao ID correto
        if (receituario.getItens() != null && codigoReceituarioGerado > 0) {
            for (ItemReceituario item : receituario.getItens()) {
                item.setReceituarioCodigo(codigoReceituarioGerado); // Agora passa o ID real!
                itemReceituarioRepository.save(item);
            }
        }
    }
}