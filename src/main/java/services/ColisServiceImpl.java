package services;

import entities.Colis;
import repositories.ColisRepository;

import java.util.List;

public class ColisServiceImpl implements ColisService {

    private ColisRepository colisRepository;

    public void setColisRepository(ColisRepository colisRepository) {
        this.colisRepository = colisRepository;
    }

    @Override
    public void save(Colis colis) {
        colisRepository.save(colis);
    }

    @Override
    public List<Colis> findAll() {
        return colisRepository.findAll();
    }

    @Override
    public Colis findById(String id) {
        return colisRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(String id) {
        colisRepository.deleteById(id);
    }

    @Override
    public List<Colis> findByLivreurId(String livreurId) {
        return colisRepository.findByLivreurId(livreurId);
    }
}
