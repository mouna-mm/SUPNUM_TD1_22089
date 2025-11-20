package data_center.td1_soa_rest.repository;

import data_center.td1_soa_rest.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
    
  
    Optional<Server> findByName(String name);
    
   
    List<Server> findByIsRunningTrue();
    
    
    List<Server> findByIsRunningFalse();
    
  
    boolean existsByName(String name);
    
   
    @Query("SELECT s FROM Server s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Server> findByNameContainingIgnoreCase(@Param("name") String name);
}