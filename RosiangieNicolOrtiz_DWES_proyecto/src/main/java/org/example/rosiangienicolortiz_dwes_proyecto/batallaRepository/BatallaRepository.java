package org.example.rosiangienicolortiz_dwes_proyecto.batallaRepository;

import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface BatallaRepository {

    public List<Batalla> findByAll();
    public Batalla findById(Long id);
    public Batalla delete(Batalla batalla);
    public Batalla save(Batalla batalla);
}
