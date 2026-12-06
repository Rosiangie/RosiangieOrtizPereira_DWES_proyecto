package org.example.rosiangienicolortiz_dwes_proyecto.batallaControlador;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaExcepciones.BatallaNula;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaService.BatallaServiceImpl;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonExcepciones.PokemonNulo;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonRepositorio.PokemonRepository;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio.PokemonServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BatallaController {

    public final BatallaServiceImpl service;
    public final PokemonServiceImpl pokemonService;

    public BatallaController(BatallaServiceImpl service, PokemonServiceImpl pokemonService){
        this.service = service;
        this.pokemonService = pokemonService;
    }



    @PostMapping("/batalla")
    public String formulariol(@RequestParam String nombre, Model model, RedirectAttributes redirectAttributes){
        try {
            PokemonDTO p = this.pokemonService.findByName(nombre);
            Batalla b = this.service.save(p);
            redirectAttributes.addFlashAttribute("aviso",
                    "La batalla fue creada con exito, Tu pokemon elegido fue " + b.getUsuario().getName() + "!GOOD LUCK¡");

            return "redirect:/batalla/" + b.getId();
        }
        catch (PokemonNulo e){
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/pokemons";
        }
    }
    @GetMapping("/batalla/{id}")
    public String verBatalla(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Batalla b = this.service.findById(id);
            model.addAttribute("batalla", b);
            return "batalla";
        } catch (BatallaNula e) {
                redirectAttributes.addFlashAttribute("error", e.getMessage());
                return "redirect:/pokemons";

        }
    }
}
