package org.example.rosiangienicolortiz_dwes_proyecto.batallaService;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;

import java.util.List;

public interface BatallaService {
    public List<Batalla> findByAll();
    public Batalla findById(Long id);
    public Batalla save(PokemonDTO pokemonDTO);
    public Batalla delete(Batalla batalla);

}
