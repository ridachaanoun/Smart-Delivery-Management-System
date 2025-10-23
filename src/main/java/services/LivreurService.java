package services;

import entities.Livreur;
import java.util.List;

public interface LivreurService {
    void save(Livreur livreur);
    List<Livreur> findAll();
    Livreur findById(Long id);
    void delete(Long id);
}
