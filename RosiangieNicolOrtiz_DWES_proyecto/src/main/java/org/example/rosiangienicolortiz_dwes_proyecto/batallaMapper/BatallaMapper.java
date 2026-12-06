package org.example.rosiangienicolortiz_dwes_proyecto.batallaMapper;

import org.example.rosiangienicolortiz_dwes_proyecto.batallaDto.BatallaDto;
import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;

public final class BatallaMapper {




    public static BatallaDto toBatallaDto(Batalla batalla){


        BatallaDto dto = new BatallaDto();
        dto.setId(batalla.getId());
        dto.setEstadoBatalla(batalla.getEstadoBatalla());
        dto.setHora(batalla.getHora());
        dto.setMovimientos(batalla.getMovimientosUsuario());
        dto.setRival(batalla.getRival());
        dto.setUsuario(batalla.getUsuario());
        dto.setRival(batalla.getRival());
        dto.setVidaRival(batalla.getVidaRival());
        dto.setVidaUsuario(batalla.getVidaUsuario());
        return dto;
    }
    public static Batalla toBatalla(BatallaDto batallaDto){
        Batalla batalla = new Batalla();
        batalla.setId(batallaDto.getId());
        batalla.setEstadoBatalla(batallaDto.getEstadoBatalla());
        batalla.setHora(batallaDto.getHora());
        batalla.setMovimientosUsuario(batallaDto.getMovimientos());
        batalla.setRival(batallaDto.getRival());
        batalla.setUsuario(batallaDto.getUsuario());
        batalla.setRival(batallaDto.getRival());
        batalla.setVidaRival(batallaDto.getVidaRival());
        batalla.setVidaUsuario(batallaDto.getVidaUsuario());
        return batalla;
    }


}
