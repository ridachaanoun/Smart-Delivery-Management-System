package entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "livreurs")
public class Livreur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String vehicule;
    private String telephone;

    // Getters and Setters
}

