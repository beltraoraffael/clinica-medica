package com.clinica.repository;

import com.clinica.model.ItemReceituario;
import com.clinica.model.Medicamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ItemReceituarioRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    private RowMapper<ItemReceituario> rowMapper = new RowMapper<ItemReceituario>() {
        @Override
        public ItemReceituario mapRow(ResultSet rs, int rowNum) throws SQLException {
            ItemReceituario item = new ItemReceituario();
            item.setCodigo(rs.getInt("codigo"));
            item.setReceituarioCodigo(rs.getInt("receituario_codigo"));
            item.setMedicamentoCodigo(rs.getInt("medicamento_codigo"));
            item.setDosagem(rs.getInt("dosagem"));
            item.setIntervaloEntreDoses(rs.getInt("intervalo_entre_doses"));
            item.setObservacao(rs.getString("observacao"));

            Medicamento medicamento = medicamentoRepository.findById(item.getMedicamentoCodigo());
            item.setMedicamento(medicamento);

            return item;
        }
    };

    public List<ItemReceituario> findByReceituarioCodigo(int receituarioCodigo) {
        return jdbcTemplate.query("SELECT * FROM item_receituario WHERE receituario_codigo = ?",
                rowMapper, receituarioCodigo);
    }

    public void save(ItemReceituario item) {
        String sql = "INSERT INTO item_receituario (receituario_codigo, medicamento_codigo, dosagem, " +
                "intervalo_entre_doses, observacao) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, item.getReceituarioCodigo(), item.getMedicamentoCodigo(),
                item.getDosagem(), item.getIntervaloEntreDoses(), item.getObservacao());
    }
}