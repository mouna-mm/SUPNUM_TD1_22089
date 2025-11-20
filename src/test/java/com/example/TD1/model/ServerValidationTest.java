package com.example.TD1.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ServerValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void validServer_NoViolations() {
        Server server = new Server();
        server.setName("valid-server-123");
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }

    @Test
    void serverName_Blank_ViolatesConstraint() {
        Server server = new Server();
        server.setName("");
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("cannot be blank")));
    }

    @Test
    void serverName_Null_ViolatesConstraint() {
        Server server = new Server();
        server.setName(null);
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertFalse(violations.isEmpty());
    }

    @Test
    void serverName_TooShort_ViolatesConstraint() {
        Server server = new Server();
        server.setName("ab"); // Only 2 characters
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("between 3 and 50")));
    }

    @Test
    void serverName_TooLong_ViolatesConstraint() {
        Server server = new Server();
        server.setName("a".repeat(51)); // 51 characters
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("between 3 and 50")));
    }

    @Test
    void serverName_InvalidCharacters_ViolatesConstraint() {
        Server server = new Server();
        server.setName("invalid@server#name"); // Contains @ and #
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("letters, numbers, hyphens, and underscores")));
    }

    @Test
    void serverName_WithSpaces_ViolatesConstraint() {
        Server server = new Server();
        server.setName("server with spaces");
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertFalse(violations.isEmpty());
    }

    @Test
    void serverName_ValidWithHyphens_NoViolations() {
        Server server = new Server();
        server.setName("server-name-123");
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }

    @Test
    void serverName_ValidWithUnderscores_NoViolations() {
        Server server = new Server();
        server.setName("server_name_123");
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }

    @Test
    void serverName_ValidAlphanumeric_NoViolations() {
        Server server = new Server();
        server.setName("Server123");
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }

    @Test
    void serverName_MinimumLength_NoViolations() {
        Server server = new Server();
        server.setName("abc"); // Exactly 3 characters
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }

    @Test
    void serverName_MaximumLength_NoViolations() {
        Server server = new Server();
        server.setName("a".repeat(50)); // Exactly 50 characters
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }

    @Test
    void serverIsRunning_Null_ViolatesConstraint() {
        Server server = new Server();
        server.setName("valid-server");
        server.setIsRunning(null);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("cannot be null")));
    }

    @Test
    void serverIsRunning_True_NoViolations() {
        Server server = new Server();
        server.setName("valid-server");
        server.setIsRunning(true);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }

    @Test
    void serverIsRunning_False_NoViolations() {
        Server server = new Server();
        server.setName("valid-server");
        server.setIsRunning(false);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertTrue(violations.isEmpty());
    }
}
