package org.example.rosiangienicolortiz_dwes_proyecto.batallaModel;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.Estado;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Moves;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;

import java.time.LocalDateTime;
import java.util.List;

public class Batalla {
    private Long id;
    private LocalDateTime hora;
    private PokemonDTO usuario;
    private PokemonDTO rival;
    private List<Moves> movimientos;
    private int vidaUsuario;
    private  int vidaRival;
    private Estado estadoBatalla;

    public Batalla(Long id, LocalDateTime hora, PokemonDTO usuario, PokemonDTO rival, List<Moves> movimientos, int vidaUsuario, int vidaRival, Estado estadoBatalla) {
        this.id = id;
        this.hora = hora;
        this.usuario = usuario;
        this.rival = rival;
        this.movimientos = movimientos;
        this.vidaUsuario = vidaUsuario;
        this.vidaRival = vidaRival;
        this.estadoBatalla = estadoBatalla;
    }
    public Batalla(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getHora() {
        return hora;
    }

    public void setHora(LocalDateTime hora) {
        this.hora = hora;
    }

    public PokemonDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(PokemonDTO usuario) {
        this.usuario = usuario;
    }

    public PokemonDTO getRival() {
        return rival;
    }

    public void setRival(PokemonDTO rival) {
        this.rival = rival;
    }

    public List<Moves> getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(List<Moves> movimientos) {
        this.movimientos = movimientos;
    }

    public int getVidaUsuario() {
        return vidaUsuario;
    }

    public void setVidaUsuario(int vidaUsuario) {
        this.vidaUsuario = vidaUsuario;
    }

    public int getVidaRival() {
        return vidaRival;
    }

    public void setVidaRival(int vidaRival) {
        this.vidaRival = vidaRival;
    }

    public Estado getEstadoBatalla() {
        return estadoBatalla;
    }

    public void setEstadoBatalla(Estado estadoBatalla) {
        this.estadoBatalla = estadoBatalla;
    }
}
