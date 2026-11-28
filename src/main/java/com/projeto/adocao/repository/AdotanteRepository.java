
package com.projeto.adocao.repository;

import com.projeto.adocao.model.Adotante;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdotanteRepository {

    private final JdbcTemplate jdbcTemplate;

    public AdotanteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Adotante buscarPorCpf(String cpf) {

        String sql = """
            SELECT *
            FROM ADOTANTE
            WHERE cpf = ?
            """;

        List<Adotante> adotantes = jdbcTemplate.query(
            sql,
            (rs, rowNum) -> new Adotante(
                rs.getInt("id_adotante"),
                rs.getString("nome"),
                rs.getString("cpf")
            ),
            cpf
        );

        return adotantes.isEmpty() ? null : adotantes.get(0);
    }

    public void cadastrar(String nome, String cpf) {

        String sql = """
            INSERT INTO ADOTANTE (nome, cpf)
            VALUES (?, ?)
            ON DUPLICATE KEY UPDATE
                id_adotante = id_adotante
            """;

        jdbcTemplate.update(sql, nome, cpf);
    }
}
