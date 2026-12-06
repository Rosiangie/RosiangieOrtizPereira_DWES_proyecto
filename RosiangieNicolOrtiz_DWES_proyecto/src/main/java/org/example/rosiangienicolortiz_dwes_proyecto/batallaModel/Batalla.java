package org.example.rosiangienicolortiz_dwes_proyecto.batallaModel;

import org.example.rosiangienicolortiz_dwes_proyecto.DTOpokemon.PokemonDTO;
import org.example.rosiangienicolortiz_dwes_proyecto.Estado;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Moves;
import org.example.rosiangienicolortiz_dwes_proyecto.pokemonModelo.Pokemon;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Batalla {
    private Long id;
    private LocalDateTime hora;
    private PokemonDTO usuario;
    private PokemonDTO rival;
    private List<Moves> movimientosUsuario;
    private List<Moves> movimientosRival;
    private int vidaUsuario;
    private  int vidaRival;
    private Estado estadoBatalla;

    public Batalla(Long id, LocalDateTime hora, PokemonDTO usuario, PokemonDTO rival, List<Moves> movimientosUsuario,List<Moves> movimientosRival, int vidaUsuario, int vidaRival, Estado estadoBatalla) {
        this.id = id;
        setHora(hora);
        this.usuario = usuario;
        this.rival = rival;
        this.movimientosUsuario = movimientosUsuario;
        this.movimientosRival = movimientosRival;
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
    return this.hora;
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

    public List<Moves> getMovimientosRival() {
        return movimientosRival;
    }

    public void setMovimientosRival(List<Moves> movimientosRival) {
        this.movimientosRival = movimientosRival;
    }

    public void setRival(PokemonDTO rival) {
        this.rival = rival;
    }

    public List<Moves> getMovimientosUsuario() {
        return movimientosUsuario;
    }

    public void setMovimientosUsuario(List<Moves> movimientos) {
        this.movimientosUsuario = movimientos;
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
