package services;

import entities.DeliveryStatus;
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

    @Override
    public Livreur updateStatus(String id, DeliveryStatus status) {
        Livreur livreur = findById(id);
        if (livreur != null) {
            // Assuming there's a setStatus method in Livreur entity
            livreur.setStatus(status);
            livreurRepository.save(livreur);
        }
        return livreur;
    }
    @Override
    public  Livreur getDeliveriesByCourierId(String courierId) {

        return livreurRepository.findByColisId(courierId).orElse(null);
    }
}
