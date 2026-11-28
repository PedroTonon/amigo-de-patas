
package com.projeto.adocao.service;

import com.projeto.adocao.model.Animal;
import com.projeto.adocao.model.Adotante;
import com.projeto.adocao.model.Adocao;

import com.projeto.adocao.repository.AnimalRepository;
import com.projeto.adocao.repository.AdotanteRepository;
import com.projeto.adocao.repository.AdocaoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class AdocaoService {

    private final AnimalRepository animalRepository;
    private final AdotanteRepository adotanteRepository;
    private final AdocaoRepository adocaoRepository;

    public AdocaoService(
        AnimalRepository animalRepository,
        AdotanteRepository adotanteRepository,
        AdocaoRepository adocaoRepository
    ) {
        this.animalRepository = animalRepository;
        this.adotanteRepository = adotanteRepository;
        this.adocaoRepository = adocaoRepository;
    }

    @Transactional
    public void registrarAdocao(
        int idAnimal,
        String nome,
        String cpf
    ) {

        Animal animal = animalRepository.buscarPorId(idAnimal);

        if (animal == null) {
            throw new IllegalStateException(
                "Animal não encontrado."
            );
        }

        boolean atualizado =
            animalRepository.marcarComoAdotado(idAnimal);

        if (!atualizado) {
            throw new IllegalStateException(
                "Este animal não está mais disponível."
            );
        }

        Adotante adotante =
            adotanteRepository.buscarPorCpf(cpf);

        if (adotante == null) {

            adotanteRepository.cadastrar(nome, cpf);

            adotante =
                adotanteRepository.buscarPorCpf(cpf);
        }

        Adocao adocao = new Adocao(
            0,
            animal,
            adotante,
            new Date()
        );

        adocaoRepository.registrar(adocao);
    }
}
