package org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon;

import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Moves;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Sprites;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Stats;

import java.util.List;

public class PokemonDTO {
    private int height;
    private Integer id;
    private String name;
    private List<Stats> stats;
    private Sprites sprites;
    private List<String> types;
    private int weight;
    private List<Moves> moves;

    public PokemonDTO() {
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Stats> getStats() {
        return stats;
    }

    public void setStats(List<Stats> stats) {
        this.stats = stats;
    }

    public Sprites getSprites() {
        return sprites;
    }

    public void setSprites(Sprites sprites) {
        this.sprites = sprites;
    }

    public List<String> getTypes() {
        return types;
    }

    public void setTypes(List<String> types) {
        this.types = types;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public List<Moves> getMoves() {
        return moves;
    }

    public void setMoves(List<Moves> moves) {
        this.moves = moves;
    }
}
