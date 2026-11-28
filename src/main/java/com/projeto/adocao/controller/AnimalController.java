
package com.projeto.adocao.controller;

import com.projeto.adocao.model.Animal;
import com.projeto.adocao.service.AnimalService;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/animais")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping("/{id}")
    public String detalhes(
        @PathVariable("id") int id,
        Model model
    ) {

        Animal animal = animalService.buscarPorId(id);

        if (animal == null) {
            return "redirect:/";
        }

        model.addAttribute("animal", animal);

        return "detalhes";
    }

    @GetMapping("/cadastro")
    public String formularioCadastro() {

        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String cadastrar(
        @RequestParam("nome") String nome,
        @RequestParam("especie") String especie,
        @RequestParam("sexo") String sexo,
        @RequestParam("idade") int idade,
        @RequestParam("porte") String porte,
        @RequestParam("descricao") String descricao,
        @RequestParam(defaultValue = "") String foto,
        Model model,
        RedirectAttributes redirectAttributes
    ) {

        nome = nome.trim();
        descricao = descricao.trim();
        foto = foto.trim();

        model.addAttribute("nome", nome);
        model.addAttribute("especie", especie);
        model.addAttribute("sexo", sexo);
        model.addAttribute("idade", idade);
        model.addAttribute("porte", porte);
        model.addAttribute("descricao", descricao);
        model.addAttribute("foto", foto);

        if (nome.isBlank() || nome.length() > 100) {

            model.addAttribute(
                "erro",
                "Informe um nome válido."
            );

            return "cadastro";
        }

        if (!List.of("Cachorro", "Gato").contains(especie)) {

            model.addAttribute(
                "erro",
                "Selecione uma espécie válida."
            );

            return "cadastro";
        }

        if (!List.of("Macho", "Femea").contains(sexo)) {

            model.addAttribute(
                "erro",
                "Selecione um sexo válido."
            );

            return "cadastro";
        }

        if (!List.of("Pequeno", "Medio", "Grande").contains(porte)) {

            model.addAttribute(
                "erro",
                "Selecione um porte válido."
            );

            return "cadastro";
        }

        if (idade < 0 || idade > 100) {

            model.addAttribute(
                "erro",
                "Informe uma idade válida."
            );

            return "cadastro";
        }

        if (descricao.isBlank() || descricao.length() > 2000) {

            model.addAttribute(
                "erro",
                "Informe uma descrição válida."
            );

            return "cadastro";
        }

        if (foto.length() > 255 ||
            (!foto.isEmpty() && !foto.startsWith("https://"))) {

            model.addAttribute(
                "erro",
                "Informe uma URL HTTPS válida de até 255 caracteres."
            );

            return "cadastro";
        }

        Animal animal = new Animal(
            0,
            nome,
            especie,
            descricao,
            sexo,
            idade,
            porte,
            foto.isEmpty() ? null : foto,
            "DISPONIVEL"
        );

        try {

            animalService.cadastrar(animal);

        } catch (DataAccessException e) {

            model.addAttribute(
                "erro",
                "Não foi possível cadastrar o animal."
            );

            return "cadastro";
        }

        redirectAttributes.addFlashAttribute(
            "mensagem",
            "Animal cadastrado com sucesso!"
        );

        return "redirect:/animais/cadastro";
    }
}
