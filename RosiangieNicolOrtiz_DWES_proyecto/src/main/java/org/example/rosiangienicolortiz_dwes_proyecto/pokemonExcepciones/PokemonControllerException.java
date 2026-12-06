package org.example.rosiangienicolortiz_dwes_proyecto.pokemonExcepciones;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class PokemonControllerException {
    @ExceptionHandler(PokemonNulo.class)
    public String pokemonNoEncontrado(PokemonNulo ex, Model model){
        model.addAttribute("mensaje", ex.getMessage());
        return "notfound";
    }
}
