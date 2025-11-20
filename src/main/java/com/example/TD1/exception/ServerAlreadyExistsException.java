package com.example.TD1.exception;


public class ServerAlreadyExistsException extends RuntimeException {
    
    public ServerAlreadyExistsException(String serverName) {
        super("Server with name '" + serverName + "' already exists");
    }
    
    public ServerAlreadyExistsException(String message, String serverName) {
        super(message);
    }
}
