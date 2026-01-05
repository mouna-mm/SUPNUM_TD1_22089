package data_center.td1_soa_soap.model;
// Sans jakarta.persistence, Java n'aurait pas d'accès à la base de données ! car (mapper une classe Java à une table de base de données (ORM - Object Relational Mapping).)
import jakarta.persistence.*;
import lombok.*;

// @Entity → chaque serveur  = une ligne dans la table
@Entity 
@Table(name = "servers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// générer automatiquement un pattern Builder qui permet de créer des instances de la classe avec une API fluente 
@Builder 
public class Server {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "ip_address", nullable = false, unique = true)
    private String ippAdress;

    @Column(nullable = false)
    private boolean status;
}


// Instance = un objet concret créé à partir d'une classe.  ,classe comme plan/model et l'objet est la la réalité construite à partir du plan