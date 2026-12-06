package org.example.rosiangienicolortiz_dwes_proyecto.pokemonRepositorio;

import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PokemonRepositoryImpl implements PokemonRepository{


//Método par cargar pokemons del Jason
    public List<Pokemon> cargarPokemons() {
        ClassPathResource json = new ClassPathResource("data/pokemon.json");
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream entrada = json.getInputStream()) {
            List<Pokemon> pokemons = mapper.readValue(entrada, new TypeReference<List<Pokemon>>() {
            });
            return pokemons;

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    //Creación de array de pokemons
    List<Pokemon> pokemones = new ArrayList<>(cargarPokemons());

    public List<Pokemon> getPokemones() {
        return pokemones;
    }

    public void setPokemones(List<Pokemon> pokemones) {
        this.pokemones = pokemones;
    }

    public PokemonRepositoryImpl(){

    }

//Metodo que devuelve el listado ciompleto de los pokemones del listado
    @Override
    public List<Pokemon> findByAll() {
        return this.pokemones;
    }

    @Override
    public Pokemon findById(Integer id) {
        Pokemon pokemon = null;
        for (Pokemon p : this.pokemones) {
            if (p.getId().equals(id)) {
                pokemon=p;
                return pokemon;
            }
        }
        return pokemon;

    }
    //Metedop ara gaurdar pokemones en el listado, si el id esta presente sustituye el pokemon antiguo por el nuevo. Sino existia el id lo añade.
    @Override
    public Pokemon save(Pokemon pokemon) {
        Pokemon p = pokemon;
        if(p.getId()==null){
            p.setId(pokemon.getId());
            this.pokemones.add(p);
            return p;
        }
        for (int i = 0; i<this.pokemones.size(); i++){
            if(this.pokemones.get(i).getId().equals(pokemon.getId())){
                this.pokemones.set(i, pokemon);
                return pokemon;
            }
        }
        return pokemon;

    }
//Metodo que elimina pokemones si los que recibe no son nulos
    @Override
    public Pokemon delete(Pokemon pokemon) {
        if(pokemon!=null){
            this.pokemones.remove(pokemon);
            return pokemon;
        }
        return null;
    }

    @Override
    public Pokemon findByName(String nombre) {
        return pokemones.stream().filter(p -> nombre.equalsIgnoreCase(p.getName().toLowerCase())).findFirst().orElse(null);
    }
}
