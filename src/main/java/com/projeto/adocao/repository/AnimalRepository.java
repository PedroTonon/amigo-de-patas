
package com.projeto.adocao.repository;

import com.projeto.adocao.model.Animal;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnimalRepository {

    private final JdbcTemplate jdbcTemplate;

    public AnimalRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Animal> animalMapper = (rs, rowNum) ->
        new Animal(
            rs.getInt("id_animal"),
            rs.getString("nome"),
            rs.getString("especie"),
            rs.getString("descricao"),
            rs.getString("sexo"),
            rs.getInt("idade"),
            rs.getString("porte"),
            rs.getString("foto"),
            rs.getString("status")
        );

    public List<Animal> listarDisponiveis() {

        String sql = """
            SELECT *
            FROM ANIMAL
            WHERE status = 'DISPONIVEL'
            """;

        return jdbcTemplate.query(sql, animalMapper);
    }

    public Animal buscarPorId(int id) {

        String sql = """
            SELECT *
            FROM ANIMAL
            WHERE id_animal = ?
            """;

        List<Animal> animais = jdbcTemplate.query(
            sql, animalMapper, id
        );

        return animais.isEmpty() ? null : animais.get(0);
    }


    public boolean marcarComoAdotado(int id) {

        String sql = """
            UPDATE ANIMAL
            SET status = 'ADOTADO'
            WHERE id_animal = ?
            AND status = 'DISPONIVEL'
            """;

        int linhasAfetadas = jdbcTemplate.update(sql, id);

        return linhasAfetadas == 1;
    }


    public void cadastrar(Animal animal) {

        String sql = """
            INSERT INTO ANIMAL (
                nome,
                especie,
                sexo,
                idade,
                porte,
                descricao,
                foto,
                status
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        jdbcTemplate.update(
            sql,
            animal.getNome(),
            animal.getEspecie(),
            animal.getSexo(),
            animal.getIdade(),
            animal.getPorte(),
            animal.getDescricao(),
            animal.getFoto(),
            animal.getStatus()
        );
    }

}
