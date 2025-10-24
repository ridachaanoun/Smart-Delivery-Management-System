package repositories;

import entities.Colis;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ColisRepository extends JpaRepository<Colis, String> {
    List<Colis> findByLivreurId(String livreurId);

}
