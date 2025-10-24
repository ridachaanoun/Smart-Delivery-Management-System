package services;

import entities.Livreur;
import repositories.LivreurRepository;

import java.util.List;

public class LivreurServiceImpl implements LivreurService {

    private LivreurRepository livreurRepository;

    // Setter for XML autowire byName
    public void setLivreurRepository(LivreurRepository livreurRepository) {
        this.livreurRepository = livreurRepository;
    }

    @Override
    public void save(Livreur livreur) {
        livreurRepository.save(livreur);
    }

    @Override
    public List<Livreur> findAll() {
        return livreurRepository.findAll();
    }

    @Override
    public Livreur findById(String id) {
        return livreurRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(String id) {
        livreurRepository.deleteById(id);
    }
}
