package org.example.rosiangienicolortiz_dwes_proyecto.batallaControlador;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaService.BatallaServiceImpl;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonRepositorio.PokemonRepository;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio.PokemonServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BatallaController {

    public final BatallaServiceImpl service;
    public final PokemonServiceImpl pokemonService;

    public BatallaController(BatallaServiceImpl service, PokemonServiceImpl pokemonService){
        this.service = service;
        this.pokemonService = pokemonService;
    }

    @GetMapping("/batalla")
    public String formulario(@RequestParam(required = false) String nombre, Model model){
        return "batalla";
    }
    @PostMapping("/batalla")
    public String formulariol(@RequestParam String nombre, Model model){
        PokemonDTO p = this.pokemonService.findByName(nombre);
        model.addAttribute("pokemon", p);
        Batalla b = this.service.save(p);

        model.addAttribute("batalla", b);

        return "batalla";
    }

}
