package org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;

import java.util.List;

public interface PokemonServicio {
    public PokemonDTO save(PokemonDTO pokemon);
    public PokemonDTO findById(Integer id);
    public PokemonDTO delete(PokemonDTO pokemon);
    public List<PokemonDTO> findByAll();


}
