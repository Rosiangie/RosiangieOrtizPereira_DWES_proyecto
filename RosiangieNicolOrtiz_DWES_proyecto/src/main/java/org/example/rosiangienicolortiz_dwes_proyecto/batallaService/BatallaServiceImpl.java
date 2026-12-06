package org.example.rosiangienicolortiz_dwes_proyecto.batallaService;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.Estado;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaExcepciones.BatallaNula;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaMapper.BatallaMapper;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaRepository.BatallaRepositoryImpl;
import org.example.rosiangienicolortiz_dwes_proyecto.mapperPokemon.PokemonMapper;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonExcepciones.PokemonNulo;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Moves;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonRepositorio.PokemonRepositoryImpl;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonServicio.PokemonServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
public class BatallaServiceImpl implements BatallaService{
    private final BatallaRepositoryImpl repositoryBatalla;
    private final PokemonServiceImpl servicePokemon;

    public BatallaServiceImpl(BatallaRepositoryImpl repositoryBatalla, PokemonServiceImpl servicePokemon){
        this.repositoryBatalla = repositoryBatalla;
        this.servicePokemon = servicePokemon;
    }

    public BatallaRepositoryImpl getRepositoryBatalla() {
        return repositoryBatalla;
    }

    public PokemonServiceImpl getRepositoryPokemon() {
        return servicePokemon;
    }

    public PokemonDTO validarReglasBatalla(PokemonDTO pokemon){
        PokemonDTO pU = this.servicePokemon.findById(pokemon.getId());
        if(pU==null){
            throw new PokemonNulo("ERROR: en validacion de datos, el pokemon que inetenta utilizar no existe, prueba con otro");
        }

        return pU;
    }

    @Override
    public List<Batalla> findByAll() {
        return this.repositoryBatalla.findByAll();
    }

    @Override
    public Batalla findById(Long id) {
        Batalla b = this.repositoryBatalla.findById(id);
        if(b==null){
            throw  new BatallaNula("ERROR: No existe ninguna batalla con id nro: " + id+ " en nuestra base de datos");
        }
        return b;
    }

    @Override
    public Batalla save(PokemonDTO p){
        ;
        PokemonDTO pR = this.servicePokemon.findByAll().get((int) (Math.random()*(this.servicePokemon.findByAll().size())));

        validarReglasBatalla(p);

        Batalla b = new Batalla();
        b.setId(this.repositoryBatalla.getSiguienteId());
        b.setUsuario(p);
        b.setHora(LocalDateTime.now());

        //Genarar movimientos aleatorios de pokemones
        List<Moves> mU = p.getMoves();
        List<Moves> mR = pR.getMoves();
        List<Moves> aleatoriosU = new ArrayList<>();
        List<Moves> aleatoriosR = new ArrayList<>();

        for(int i = 0; i<4; i++){
            aleatoriosU.add(mU.get((int)(Math.random()* mU.size())));
        }
        b.setMovimientosUsuario(aleatoriosU);

        for(int i = 0; i<4; i++){
            aleatoriosR.add(mR.get((int)(Math.random()* mR.size())));
        }

        b.setMovimientosRival(aleatoriosR);

        //ubicar vida
        b.setVidaUsuario(p.getStats().stream().filter(v-> v.getName().equals("hp")).findFirst().map(v-> v.getValue()).orElse(0));
        b.setRival(pR);
        b.setVidaRival(pR.getStats().stream().filter(v-> v.getName().equals("hp")).findFirst().map(v->v.getValue()).orElse(0));
        b.setEstadoBatalla(Estado.CURSO);
        this.repositoryBatalla.save(b);

        return b;
    }

    @Override
    public Batalla delete(Batalla batalla) {
        if(batalla==null){
            throw new BatallaNula("La batalla que intenta borrar no existe");
        }
        this.repositoryBatalla.delete(batalla);
        return batalla;
    }
}
