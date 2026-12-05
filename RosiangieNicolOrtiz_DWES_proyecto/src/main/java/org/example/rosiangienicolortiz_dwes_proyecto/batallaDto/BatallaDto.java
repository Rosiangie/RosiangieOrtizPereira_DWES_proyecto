package org.example.rosiangienicolortiz_dwes_proyecto.batallaDto;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.Estado;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Moves;

import java.time.LocalDateTime;
import java.util.List;

public class BatallaDto {
    private Long id;
    private LocalDateTime hora;
    private PokemonDTO usuario;
    private PokemonDTO rival;
    private List<Moves> movimientos;
    private int vidaUsuario;
    private  int vidaRival;
    private Estado estadoBatalla;

    public BatallaDto() {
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
