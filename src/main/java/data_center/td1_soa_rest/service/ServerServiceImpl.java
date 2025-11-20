package data_center.td1_soa_rest.service;

import data_center.td1_soa_rest.exception.ServerAlreadyExistsException;
import data_center.td1_soa_rest.exception.ServerNotFoundException;
import data_center.td1_soa_rest.exception.ServerRunningException;
import data_center.td1_soa_rest.model.Server;
import data_center.td1_soa_rest.repository.InMemoryServerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
@Transactional
public class ServerServiceImpl implements ServerService {
    
    private final InMemoryServerRepository serverRepository;
    
    @Autowired
    public ServerServiceImpl(InMemoryServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }
    
    @Override
    public Server createServer(Server server) {
       
        if (serverRepository.existsByName(server.getName())) {
            throw new ServerAlreadyExistsException(server.getName());
        }
        
        
        if (server.getIsRunning() == null) {
            server.setIsRunning(false);
        }
        
        return serverRepository.save(server);
    }
    
    @Override
    public List<Server> getAllServers() {
        return serverRepository.findAll();
    }
    
    @Override
    public Optional<Server> getServerById(Long id) {
        return serverRepository.findById(id);
    }
    
    @Override
    public Optional<Server> getServerByName(String name) {
        return serverRepository.findByName(name);
    }
    
    @Override
    public Server renameServer(Long id, String newName) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new ServerNotFoundException(id));
        
        // Check if new name already exists
        if (!server.getName().equals(newName) && serverRepository.existsByName(newName)) {
            throw new ServerAlreadyExistsException(newName);
        }
        
        server.setName(newName);
        return serverRepository.save(server);
    }
    
    @Override
    public Boolean getServerStatus(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new ServerNotFoundException(id));
        
        return server.getIsRunning();
    }
    
    @Override
    public Server startServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new ServerNotFoundException(id));
        
        server.setIsRunning(true);
        return serverRepository.save(server);
    }
    
    @Override
    public Server stopServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new ServerNotFoundException(id));
        
        server.setIsRunning(false);
        return serverRepository.save(server);
    }
    
    @Override
    public void deleteServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new ServerNotFoundException(id));
        
       
        if (server.getIsRunning()) {
            throw new ServerRunningException(server.getName());
        }
        
        serverRepository.delete(server);
    }
    
    @Override
    public boolean serverExistsByName(String name) {
        return serverRepository.existsByName(name);
    }
}