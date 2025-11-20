package com.example.TD1.exception;


public class ServerNotFoundException extends RuntimeException {
    
    public ServerNotFoundException(String message) {
        super(message);
    }
    
    public ServerNotFoundException(Long id) {
        super("Server not found with id: " + id);
    }
    
    public ServerNotFoundException(String field, String value) {
        super("Server not found with " + field + ": " + value);
    }
}
