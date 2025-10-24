package repositories;

import entities.Livreur;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface LivreurRepository extends JpaRepository<Livreur, String> {
    @Query("select l from Livreur l join fetch l.colisList c where c.id = :id")
    Optional<Livreur> findByColisId(@Param("id") String id);
}
