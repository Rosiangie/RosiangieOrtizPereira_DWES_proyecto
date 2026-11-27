package org.example.rosiangienicolortiz_dwes_proyecto.Servicios;

import org.example.rosiangienicolortiz_dwes_proyecto.Modelo.Pokemon;
import org.example.rosiangienicolortiz_dwes_proyecto.PokemonNulo;
import org.example.rosiangienicolortiz_dwes_proyecto.repositorios.PokemonRepositoryImpl;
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
    public Pokemon findById(Long id) {
        Pokemon p = this.repository.findById(id);
        if (p==null) {
            throw new PokemonNulo("El "+id+" No existe dentro de nuetra lista");
        }
        return p;
        }


    @Override
    public Pokemon delete(Pokemon pokemon) {
        ;
    }

    @Override
    public List<Pokemon> findByAll() {
        return List.of();
    }
}
