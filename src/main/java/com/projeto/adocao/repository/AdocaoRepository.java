
package com.projeto.adocao.repository;

import com.projeto.adocao.model.Adocao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdocaoRepository {

    private final JdbcTemplate jdbcTemplate;

    public AdocaoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void registrar(Adocao adocao) {

        String sql = """
            INSERT INTO ADOCAO (
                id_animal,
                id_adotante,
                data_adocao
            )
            VALUES (?, ?, ?)
            """;

        jdbcTemplate.update(
            sql,
            adocao.getIDAnimal(),
            adocao.getIDAdotante(),
            new java.sql.Date(adocao.getData().getTime())
        );
    }
}
