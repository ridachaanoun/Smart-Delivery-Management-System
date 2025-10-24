package entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Data
@Table(name = "colis")
public class Colis {

    @Id
    @UuidGenerator
    private String id;

    private String destinataire;
    private String adresse;
    private double poids;
    private String statut;

    @ManyToOne
    @JoinColumn(name = "livreur_id")
    private Livreur livreur;

}
