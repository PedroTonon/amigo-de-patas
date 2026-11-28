package com.projeto.adocao.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteBancoController {

    private final JdbcTemplate jdbcTemplate;

    public TesteBancoController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/teste-banco")
    public String testarConexao() {

        Integer quantidade = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM ANIMAL",
            Integer.class
        );

        return "Conexao funcionando! Animais cadastrados: "
                + quantidade;
    }
}