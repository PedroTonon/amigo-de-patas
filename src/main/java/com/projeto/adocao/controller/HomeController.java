package com.projeto.adocao.controller;

import com.projeto.adocao.model.Animal;
import com.projeto.adocao.service.AnimalService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final AnimalService animalService;

    public HomeController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping("/")
    public String home(
        @RequestParam(defaultValue = "") String busca,
        @RequestParam(defaultValue = "") String especie,
        @RequestParam(defaultValue = "") String sexo,
        @RequestParam(defaultValue = "") String porte,
        @RequestParam(required = false) Integer idade,
        Model model
    ) {

        List<Animal> resultado = animalService
            .listarDisponiveis()
            .stream()

            .filter(a -> a.getNome().toLowerCase()
                .contains(busca.toLowerCase()))

            .filter(a -> especie.isBlank()
                || a.getEspecie().equalsIgnoreCase(especie))

            .filter(a -> sexo.isBlank()
                || a.getSexo().equalsIgnoreCase(sexo))

            .filter(a -> porte.isBlank()
                || a.getPorte().equalsIgnoreCase(porte))

            .filter(a -> idade == null
                || a.getIdade() <= idade)

            .toList();

        model.addAttribute("animais", resultado);
        model.addAttribute("busca", busca);
        model.addAttribute("especie", especie);
        model.addAttribute("sexo", sexo);
        model.addAttribute("porte", porte);
        model.addAttribute("idade", idade);

        return "index";
    }
}
