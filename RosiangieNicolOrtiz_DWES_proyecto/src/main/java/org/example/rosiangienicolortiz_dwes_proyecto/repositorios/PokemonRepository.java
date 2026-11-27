package org.example.rosiangienicolortiz_dwes_proyecto.repositorios;

import org.example.rosiangienicolortiz_dwes_proyecto.Modelo.Pokemon;

import java.util.List;

public interface PokemonRepository {
    public List<Pokemon> findByAll();
    public Pokemon findById(Long id);
    public Pokemon save(Pokemon pokemon);
    public Pokemon delete(Pokemon pokemon);
}
