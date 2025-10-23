package services;

import entities.Colis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositories.ColisRepository;

import java.util.List;

@Service
public class ColisServiceImpl implements ColisService {

    @Autowired
    private ColisRepository colisRepository;

    @Override
    public void save(Colis colis) {
        colisRepository.save(colis);
    }

    @Override
    public List<Colis> findAll() {
        return colisRepository.findAll();
    }

    @Override
    public Colis findById(Long id) {
        return colisRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        colisRepository.deleteById(id);
    }

    @Override
    public List<Colis> findByLivreurId(Long livreurId) {
        return colisRepository.findByLivreurId(livreurId);
    }
}
