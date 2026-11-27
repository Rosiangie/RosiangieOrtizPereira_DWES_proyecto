package org.example.rosiangienicolortiz_dwes_proyecto.Servicios;

import org.example.rosiangienicolortiz_dwes_proyecto.Modelo.Pokemon;

import java.util.List;

public interface PokemonServicio {
    public Pokemon save(Pokemon pokemon);
    public Pokemon findById(Long id);
    public Pokemon delete(Pokemon pokemon);
    public List<Pokemon> findByAll();


}
