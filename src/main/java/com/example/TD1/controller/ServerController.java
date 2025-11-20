package com.example.TD1.controller;

import com.example.TD1.model.Server;
import com.example.TD1.service.ServerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Server management endpoints
 */
@RestController
@RequestMapping("/api/servers")
@Tag(name = "Server Management", description = "API for managing servers")
public class ServerController {
    
    private final ServerService serverService;
    
    @Autowired
    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }
    
  
    @PostMapping
    @Operation(summary = "Create a new server", description = "Creates a new server with the provided name and status")
    public ResponseEntity<Server> createServer(@Valid @RequestBody Server server) {
        Server createdServer = serverService.createServer(server);
        return new ResponseEntity<>(createdServer, HttpStatus.CREATED);
    }
    
   
    @GetMapping
    @Operation(summary = "Get all servers", description = "Retrieves a list of all servers")
    public ResponseEntity<List<Server>> getAllServers() {
        List<Server> servers = serverService.getAllServers();
        return ResponseEntity.ok(servers);
    }
    
   
    @GetMapping("/{id}")
    @Operation(summary = "Get server by ID", description = "Retrieves a server by its unique identifier")
    public ResponseEntity<Server> getServerById(@PathVariable Long id) {
        Server server = serverService.getServerById(id)
                .orElseThrow(() -> new com.example.TD1.exception.ServerNotFoundException(id));
        return ResponseEntity.ok(server);
    }
    
  
    @GetMapping("/name/{name}")
    @Operation(summary = "Get server by name", description = "Retrieves a server by its name")
    public ResponseEntity<Server> getServerByName(@PathVariable String name) {
        Server server = serverService.getServerByName(name)
                .orElseThrow(() -> new com.example.TD1.exception.ServerNotFoundException("name", name));
        return ResponseEntity.ok(server);
    }
    
  
    @PutMapping("/{id}/rename")
    @Operation(summary = "Rename a server", description = "Updates the name of an existing server")
    public ResponseEntity<Server> renameServer(@PathVariable Long id, @RequestParam String newName) {
        Server renamedServer = serverService.renameServer(id, newName);
        return ResponseEntity.ok(renamedServer);
    }
    
  
    @GetMapping("/{id}/status")
    @Operation(summary = "Get server status", description = "Retrieves the current status of a server (running/stopped)")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        Boolean status = serverService.getServerStatus(id);
        return ResponseEntity.ok(status);
    }
    
  
    @PostMapping("/{id}/start")
    @Operation(summary = "Start a server", description = "Sets the server status to running")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        Server startedServer = serverService.startServer(id);
        return ResponseEntity.ok(startedServer);
    }
    
   
    @PostMapping("/{id}/stop")
    @Operation(summary = "Stop a server", description = "Sets the server status to stopped")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        Server stoppedServer = serverService.stopServer(id);
        return ResponseEntity.ok(stoppedServer);
    }
    
  
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a server", description = "Deletes a server. Cannot delete a running server.")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}
