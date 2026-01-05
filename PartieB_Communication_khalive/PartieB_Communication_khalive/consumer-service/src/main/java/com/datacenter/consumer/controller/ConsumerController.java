package com.datacenter.consumer.controller;

import com.datacenter.consumer.model.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
public class ConsumerController {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${middle.service.url}")
    private String middleServiceUrl;

    @GetMapping
    public List<Server> getServers() {
        ResponseEntity<List<Server>> response = restTemplate.exchange(
                middleServiceUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Server>>() {}
        );
        return response.getBody();
    }

    @GetMapping("/{id}")
    public Server getServerById(@PathVariable String id) {
        return restTemplate.getForObject(middleServiceUrl + "/" + id, Server.class);
    }

    @PostMapping
    public Server createServer(@RequestBody Server server) {
        return restTemplate.postForObject(middleServiceUrl, server, Server.class);
    }

    @DeleteMapping("/{id}")
    public boolean deleteServer(@PathVariable String id) {
        restTemplate.delete(middleServiceUrl + "/" + id);
        return true; 
    }

    @PutMapping("/{id}/rename")
    public Server renameServer(@PathVariable String id, @RequestParam String newName) {
        
        ResponseEntity<Server> response = restTemplate.exchange(
            middleServiceUrl + "/" + id + "/rename?newName=" + newName,
            HttpMethod.PUT,
            null,
            Server.class
        );
        return response.getBody();
    }

    @PostMapping("/{id}/start")
    public Server startServer(@PathVariable String id) {
        return restTemplate.postForObject(middleServiceUrl + "/" + id + "/start", null, Server.class);
    }

    @PostMapping("/{id}/stop")
    public Server stopServer(@PathVariable String id) {
        return restTemplate.postForObject(middleServiceUrl + "/" + id + "/stop", null, Server.class);
    }

    @GetMapping("/{id}/status")
    public boolean getServerStatus(@PathVariable String id) {
        return restTemplate.getForObject(middleServiceUrl + "/" + id + "/status", Boolean.class);
    }
}
