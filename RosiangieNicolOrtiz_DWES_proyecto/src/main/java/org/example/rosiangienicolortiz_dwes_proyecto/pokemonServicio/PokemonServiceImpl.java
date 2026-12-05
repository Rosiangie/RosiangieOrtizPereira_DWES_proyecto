package org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.mapperPokemon.PokemonMapper;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonExcepciones.PokemonNulo;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonRepositorio.PokemonRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class PokemonServiceImpl implements PokemonServicio{

    private final PokemonRepositoryImpl repository;

    public PokemonServiceImpl(PokemonRepositoryImpl repository){
        this.repository=repository;
    }

    @Override
    public PokemonDTO save(PokemonDTO pokemonDto) {
        if(pokemonDto==null){
            throw new PokemonNulo("El pokemon no se puede gaurdar por esta vacio");
        }

        Pokemon pokemon = PokemonMapper.toPokemon(pokemonDto);
        this.repository.save(pokemon);
        return pokemonDto;
    }

    @Override
    public PokemonDTO findById(Integer id) {
        Pokemon p = this.repository.findById(id);
        if (p==null) {
            throw new PokemonNulo("El "+id+" No existe dentro de nuetra lista");
        }
        PokemonDTO mapeo = PokemonMapper.toPokemonDTO(p);

        return mapeo;
        }


    @Override
    public PokemonDTO delete(PokemonDTO pokemon) {
        if(pokemon==null){
            throw new PokemonNulo("El pokemon el pokemon que intenta eliminar tiene ubn valor nulo");
        }
        Pokemon mapeo = PokemonMapper.toPokemon(pokemon);

        this.repository.delete(mapeo);
        return pokemon;

    }

    @Override
    public List<PokemonDTO> findByAll() {
        List<PokemonDTO> lista = new ArrayList<>();

        for(int i = 0; i<this.repository.findByAll().size(); i++){
            PokemonDTO p = PokemonMapper.toPokemonDTO(this.repository.findByAll().get(i));
            lista.add(p);
        }
        return  lista;
    }

    @Override
    public PokemonDTO findByName(String nombre) {
        if(nombre==null||nombre.isBlank()){
            throw new PokemonNulo("El valor del nombre no puede ser nulo");
        }
        Pokemon p = this.repository.findByName(nombre);
        if(p==null){
            throw new PokemonNulo("El Pokemon que intenta utilizar para la batalla no existe");
        }
        return PokemonMapper.toPokemonDTO(p);

    }
}
