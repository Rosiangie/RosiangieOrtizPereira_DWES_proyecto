package org.example.rosiangienicolortiz_dwes_proyecto.mapperPokemon;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;

public final class PokemonMapper {

    public static PokemonDTO toPokemonDTO(Pokemon pokemon){
        PokemonDTO dto = new PokemonDTO();
        dto.setId(pokemon.getId());
        dto.setName(pokemon.getName());
        dto.setHeight(pokemon.getHeight());
        dto.setTypes(pokemon.getTypes());
        dto.setMoves(pokemon.getMoves());
        dto.setStats(pokemon.getStats());
        dto.setSprites(pokemon.getSprites());

        return dto;
    }
    public static Pokemon toPokemon(PokemonDTO pokemonDTO){
        Pokemon p = new Pokemon();
        p.setId(pokemonDTO.getId());
        p.setName(pokemonDTO.getName());
        p.setHeight(pokemonDTO.getHeight());
        p.setTypes(pokemonDTO.getTypes());
        p.setMoves(pokemonDTO.getMoves());
        p.setStats(pokemonDTO.getStats());
        p.setSprites(pokemonDTO.getSprites());

        return p;
    }


}
