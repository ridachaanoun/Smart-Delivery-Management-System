package services;

import entities.Livreur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositories.LivreurRepository;

import java.util.List;

@Service
public class LivreurServiceImpl implements LivreurService {

    @Autowired
    private LivreurRepository livreurRepository;

    public void save(Livreur livreur) {
        livreurRepository.save(livreur);
    }

    public List<Livreur> findAll() {
        return livreurRepository.findAll();
    }

    public Livreur findById(Long id) {
        return livreurRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        livreurRepository.deleteById(id);
    }
}
