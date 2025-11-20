package data_center.td1_soa_rest.repository;

import data_center.td1_soa_rest.model.Server;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@Repository
public class InMemoryServerRepository {
    
    private final Map<Long, Server> servers = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);
    private final Map<String, Server> serversByName = new ConcurrentHashMap<>();
    
    public Server save(Server server) {
        if (server.getId() == null) {
            server.setId(idCounter.getAndIncrement());
        }
        server.setCreatedAt(server.getCreatedAt() != null ? server.getCreatedAt() : LocalDateTime.now());
        server.setUpdatedAt(LocalDateTime.now());
        
        servers.put(server.getId(), server);
        serversByName.put(server.getName(), server);
        return server;
    }
    
    public Optional<Server> findById(Long id) {
        return Optional.ofNullable(servers.get(id));
    }
    
    public List<Server> findAll() {
        return new ArrayList<>(servers.values());
    }
    
    public Optional<Server> findByName(String name) {
        return Optional.ofNullable(serversByName.get(name));
    }
    
    public List<Server> findByIsRunningTrue() {
        return servers.values().stream()
                .filter(Server::getIsRunning)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    public List<Server> findByIsRunningFalse() {
        return servers.values().stream()
                .filter(server -> !server.getIsRunning())
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    public boolean existsByName(String name) {
        return serversByName.containsKey(name);
    }
    
    public void deleteById(Long id) {
        Server server = servers.remove(id);
        if (server != null) {
            serversByName.remove(server.getName());
        }
    }
    
    public void delete(Server server) {
        if (server != null) {
            servers.remove(server.getId());
            serversByName.remove(server.getName());
        }
    }
}