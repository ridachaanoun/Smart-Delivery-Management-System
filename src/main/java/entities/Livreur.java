package entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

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

    // Getters and Setters
}

