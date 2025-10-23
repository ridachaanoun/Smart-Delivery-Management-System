package services;

import entities.Colis;
import java.util.List;

public interface ColisService {
    void save(Colis colis);
    List<Colis> findAll();
    Colis findById(Long id);
    void delete(Long id);
    List<Colis> findByLivreurId(Long livreurId);
}
