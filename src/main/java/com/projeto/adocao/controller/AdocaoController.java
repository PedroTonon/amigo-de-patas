
package com.projeto.adocao.controller;

import com.projeto.adocao.model.Animal;
import com.projeto.adocao.service.AnimalService;
import com.projeto.adocao.service.AdocaoService;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/adocao")
public class AdocaoController {

    private final AnimalService animalService;
    private final AdocaoService adocaoService;

    public AdocaoController(
        AnimalService animalService,
        AdocaoService adocaoService
    ) {
        this.animalService = animalService;
        this.adocaoService = adocaoService;
    }

    @GetMapping("/{id}")
    public String formulario(
        @PathVariable("id") int id,
        Model model
    ) {

        Animal animal = animalService.buscarPorId(id);

        if (animal == null ||
            !"DISPONIVEL".equals(animal.getStatus())) {

            return "redirect:/";
        }

        model.addAttribute("animal", animal);

        return "adocao";
    }

    @PostMapping("/{id}")
    public String solicitarAdocao(
        @PathVariable("id") int id,
        @RequestParam("nome") String nome,
        @RequestParam("cpf") String cpf,
        Model model,
        RedirectAttributes redirectAttributes
    ) {

        Animal animal = animalService.buscarPorId(id);

        if (animal == null ||
            !"DISPONIVEL".equals(animal.getStatus())) {

            return "redirect:/";
        }

        nome = nome.trim();
        cpf = cpf.trim().replace(".", "").replace("-", "");

        model.addAttribute("animal", animal);
        model.addAttribute("nome", nome);
        model.addAttribute("cpf", cpf);

        if (nome.isBlank() || nome.length() > 100
              || !nome.matches("[\\p{L}]+(?:[ '\\-][\\p{L}]+)*")) {
            model.addAttribute("erro", "Informe um nome válido.");
            return "adocao";
        }

        if (!cpf.matches("[0-9]{11}")) {

            model.addAttribute(
                "erro",
                "O CPF deve possuir 11 números."
            );

            return "adocao";
        }

        try {

            adocaoService.registrarAdocao(id, nome, cpf);

        } catch (IllegalStateException e) {

            model.addAttribute("erro", e.getMessage());

            return "adocao";

        } catch (DataAccessException e) {

            model.addAttribute(
                "erro",
                "Não foi possível registrar a adoção."
            );

            return "adocao";
        }

        redirectAttributes.addFlashAttribute(
            "nomeAnimal",
            animal.getNome()
        );

        return "redirect:/adocao/sucesso";
    }

    @GetMapping("/sucesso")
    public String sucesso(Model model) {

        if (!model.containsAttribute("nomeAnimal")) {
            return "redirect:/";
        }

        return "adocao-sucesso";
    }
}
