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



    @PostMapping("/batalla")
    public String formulariol(@RequestParam String nombre, Model model){
        PokemonDTO p = this.pokemonService.findByName(nombre);
        if(p==null){
            return "redirect:/batalla";
        }
        model.addAttribute("pokemon", p);
        Batalla b = this.service.save(p);

        return "redirect:/batalla/"+ b.getId();
    }
    @GetMapping("/batalla/{id}")
    public String verBatalla(@PathVariable Long id, Model model) {
        Batalla b = this.service.findById(id);
        if (b == null) {
            return "redirect:/pokemons";
        }

        model.addAttribute("batalla", b);
        return "batalla"; // cambia por el nombre exacto de tu plantilla HTML sin .html
    }


}
