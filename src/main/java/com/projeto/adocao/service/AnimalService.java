
package com.projeto.adocao.service;

import com.projeto.adocao.model.Animal;
import com.projeto.adocao.repository.AnimalRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    public List<Animal> listarDisponiveis() {
        return animalRepository.listarDisponiveis();
    }

    public Animal buscarPorId(int id) {
        return animalRepository.buscarPorId(id);
    }

    public void cadastrar(Animal animal) {
        animalRepository.cadastrar(animal);
    }
}
