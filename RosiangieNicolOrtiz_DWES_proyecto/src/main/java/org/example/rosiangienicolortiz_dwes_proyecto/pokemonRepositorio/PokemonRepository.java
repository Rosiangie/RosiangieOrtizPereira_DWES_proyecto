package org.example.rosiangienicolortiz_dwes_proyecto.pokemonRepositorio;

import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;

import java.util.List;

public interface PokemonRepository {
    public List<Pokemon> findByAll();
    public Pokemon findById(Integer id);
    public Pokemon save(Pokemon pokemon);
    public Pokemon delete(Pokemon pokemon);
    public Pokemon findByName(String nombre);
}
