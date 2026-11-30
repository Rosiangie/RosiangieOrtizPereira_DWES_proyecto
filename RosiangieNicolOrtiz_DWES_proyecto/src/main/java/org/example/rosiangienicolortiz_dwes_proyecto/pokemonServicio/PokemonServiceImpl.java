package org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio;

import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonExcepciones.PokemonNulo;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonRepositorio.PokemonRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PokemonServiceImpl implements PokemonServicio{

    private final PokemonRepositoryImpl repository;

    public PokemonServiceImpl(PokemonRepositoryImpl repository){
        this.repository=repository;
    }

    @Override
    public Pokemon save(Pokemon pokemon) {
        if(pokemon==null){
            throw new PokemonNulo("El pokemon no se puede gaurdar por esta vacio");
        }
        this.repository.save(pokemon);
        return pokemon;
    }

    @Override
    public Pokemon findById(Integer id) {
        Pokemon p = this.repository.findById(id);
        if (p==null) {
            throw new PokemonNulo("El "+id+" No existe dentro de nuetra lista");
        }
        return p;
        }


    @Override
    public Pokemon delete(Pokemon pokemon) {
        if(pokemon==null){
            throw new PokemonNulo("El pokemon el pokemon que intenta eliminar tiene ubn valor nulo");
        }
        return this.repository.delete(pokemon);

    }

    @Override
    public List<Pokemon> findByAll() {
        return  this.repository.findByAll();
    }
}
