package org.example.rosiangienicolortiz_dwes_proyecto.batallaRepository;

import org.example.rosiangienicolortiz_dwes_proyecto.batallaModel.Batalla;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class BatallaRepositoryImpl implements BatallaRepository{
    private final List<Batalla> repository;

    public Long getSiguienteId() {
        return siguienteId;
    }

    public void setSiguienteId(Long siguienteId) {
        this.siguienteId = siguienteId;
    }

    private Long siguienteId = 0L;

    public BatallaRepositoryImpl(List<Batalla> repository){
        this.repository = repository;
    }

    public List<Batalla> getRepository() {
        return repository;
    }

    public Long getId() {
        return siguienteId;
    }

    public void setId(Long id) {
        this.siguienteId = id;
    }

    @Override
    public List<Batalla> findByAll() {
        return this.repository;
    }

    @Override
    public Batalla findById(Long id) {
        Batalla b = new Batalla();

        for(int i = 0; i<this.repository.size(); i++){
            if(this.repository.get(i).getId().equals(id)){
                b = this.repository.get(i);
            }
        }
        return b;
    }

    @Override
    public Batalla delete(Batalla batalla) {
        Batalla b = findById(batalla.getId());
        if(b!=null){
            this.repository.remove(b);
        }
        return b;
    }

    @Override
    public Batalla save(Batalla batalla) {
        Batalla b = findById(batalla.getId());
        if(b==null){
            b.setId(this.siguienteId);
            siguienteId++;
            this.repository.add(b);
        }
        for (int i = 0; i<this.repository.size(); i++){
            if(this.getRepository().get(i).getId().equals(batalla.getId())){
                this.getRepository().set(i, b);
            }
        }

        return null;
    }
}
