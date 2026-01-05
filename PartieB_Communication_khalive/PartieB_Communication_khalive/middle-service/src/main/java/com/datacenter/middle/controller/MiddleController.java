package com.datacenter.middle.controller;

import com.datacenter.middle.client.SoapClient;
import com.datacenter.middle.wsdl.ServerType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
public class MiddleController {

    @Autowired
    private SoapClient soapClient;

    @GetMapping
    public List<ServerType> getAllServers() {
        return soapClient.getAllServers();
    }

    @GetMapping("/{id}")
    public ServerType getServerById(@PathVariable String id) {
        return soapClient.getServerById(id);
    }
    
    @PostMapping
    public ServerType createServer(@RequestBody ServerType server) {
        // We use ServerType as DTO for simplicity, though cleaner to use a separate DTO
        return soapClient.createServer(server.getName(), server.getIpAddress());
    }
    
    @DeleteMapping("/{id}")
    public boolean deleteServer(@PathVariable String id) {
        return soapClient.deleteServer(id);
    }
    @PutMapping("/{id}/rename")
    public ServerType renameServer(@PathVariable String id, @RequestParam String newName) {
        return soapClient.renameServer(id, newName);
    }
    
    @PostMapping("/{id}/start")
    public ServerType startServer(@PathVariable String id) {
        return soapClient.startServer(id);
    }
    
    @PostMapping("/{id}/stop")
    public ServerType stopServer(@PathVariable String id) {
        return soapClient.stopServer(id);
    }
    
    @GetMapping("/{id}/status")
    public boolean getServerStatus(@PathVariable String id) {
        return soapClient.getServerStatus(id);
    }
}
