package data_center.td1_soa_soap.repository;

import data_center.td1_soa_soap.model.Server;
// Sans JpaRepository, il faudrait écrire manuellement toutes les requêtes SQL !
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
    // JpaRepository fournit déjà les méthodes CRUD (save, findAll, findById, deleteById, etc.)
}


// Classe = implémente (contient le code réel),tandisque Interface = définit un contrat (les méthodes à implémenter) .