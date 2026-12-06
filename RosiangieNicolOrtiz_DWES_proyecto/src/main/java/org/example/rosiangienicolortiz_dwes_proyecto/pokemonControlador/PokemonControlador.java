package org.example.rosiangienicolortiz_dwes_proyecto.pokemonControlador;

import jakarta.validation.Valid;
import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaService.BatallaServiceImpl;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Entrenador;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio.PokemonServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PokemonControlador {
    private final PokemonServiceImpl service;

    public PokemonControlador(PokemonServiceImpl servicio){
        this.service = servicio;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        return "index";
    }

    @PostMapping("/pokemons")
    public String lista(@Valid @ModelAttribute("entrenador") Entrenador entrenador, BindingResult errores, RedirectAttributes r, Model model) {
        if (errores.hasErrors()) {
            return "index";
        }
        return "redirect:/pokemons";
    }


    @GetMapping("/pokemons")
    public String todos(Model model) {
        model.addAttribute("lista", this.service.findByAll());
        return "pokemons";
    }

    @GetMapping("/pokemons/{id}")
    public String detalle(@PathVariable("id") Integer id, Model model) {
        PokemonDTO pokemon =  this.service.findById(id);
        if (pokemon == null) {
            return "notfound";
        }
        model.addAttribute("pokemon", this.service.findById(id));
        return "detalle";


    }


}

