package entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;

@Entity
@Data
@Table(name = "livreurs")
public class Livreur {

    @Id
    @UuidGenerator
    private String id;

    private String nom;
    private String prenom;
    private String vehicule;
    private String telephone;
    private DeliveryStatus status;

    @OneToMany(mappedBy = "livreur", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Colis> colisList;
}

