package sn.f.dev.sama_microservice_api_rest.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Sector {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Relation OneToMany avec Niveau
    @OneToMany(mappedBy = "sector", cascade = CascadeType.ALL)
    private List<Classe> classes;

}
