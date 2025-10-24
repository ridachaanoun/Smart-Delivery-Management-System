package services;

import entities.DeliveryStatus;
import entities.Livreur;
import java.util.List;

public interface LivreurService {
    void save(Livreur livreur);
    List<Livreur> findAll();
    Livreur findById(String id);
    void delete(String id);
    Livreur updateStatus(String id, DeliveryStatus status);
   Livreur getDeliveriesByCourierId(String courierId);
}
