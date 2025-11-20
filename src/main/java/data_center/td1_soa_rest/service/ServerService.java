package data_center.td1_soa_rest.service;

import data_center.td1_soa_rest.model.Server;
import java.util.List;
import java.util.Optional;


public interface ServerService {
    
  
    Server createServer(Server server);
    
    
    List<Server> getAllServers();
    

    Optional<Server> getServerById(Long id);
    

    Optional<Server> getServerByName(String name);
    
   
    Server renameServer(Long id, String newName);
    
   
    Boolean getServerStatus(Long id);
    

    Server startServer(Long id);
    
  
    Server stopServer(Long id);
    
  
    void deleteServer(Long id);
    

    boolean serverExistsByName(String name);
}