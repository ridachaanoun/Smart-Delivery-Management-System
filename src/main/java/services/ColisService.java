package services;

import entities.Colis;
import java.util.List;

public interface ColisService {
    void save(Colis colis);
    List<Colis> findAll();
    Colis findById(String id);
    void delete(String id);
    List<Colis> findByLivreurId(String livreurId);
}
