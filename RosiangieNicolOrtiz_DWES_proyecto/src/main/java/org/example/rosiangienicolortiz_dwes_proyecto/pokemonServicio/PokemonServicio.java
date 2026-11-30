package org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio;

import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;

import java.util.List;

public interface PokemonServicio {
    public Pokemon save(Pokemon pokemon);
    public Pokemon findById(Integer id);
    public Pokemon delete(Pokemon pokemon);
    public List<Pokemon> findByAll();


}
