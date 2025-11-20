package com.example.TD1.service;

import com.example.TD1.exception.ServerAlreadyExistsException;
import com.example.TD1.exception.ServerNotFoundException;
import com.example.TD1.exception.ServerRunningException;
import com.example.TD1.model.Server;
import com.example.TD1.repository.ServerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServerServiceImplTest {

    @Mock
    private ServerRepository serverRepository;

    @InjectMocks
    private ServerServiceImpl serverService;

    private Server testServer;

    @BeforeEach
    void setUp() {
        testServer = new Server();
        testServer.setId(1L);
        testServer.setName("test-server");
        testServer.setIsRunning(false);
        testServer.setCreatedAt(LocalDateTime.now());
        testServer.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    void createServer_Success() {
        when(serverRepository.existsByName(anyString())).thenReturn(false);
        when(serverRepository.save(any(Server.class))).thenReturn(testServer);

        Server result = serverService.createServer(testServer);

        assertNotNull(result);
        assertEquals("test-server", result.getName());
        verify(serverRepository).save(testServer);
    }

    @Test
    void createServer_DuplicateName_ThrowsException() {
        when(serverRepository.existsByName("test-server")).thenReturn(true);

        assertThrows(ServerAlreadyExistsException.class, () -> {
            serverService.createServer(testServer);
        });

        verify(serverRepository, never()).save(any(Server.class));
    }

    @Test
    void createServer_NullIsRunning_SetsDefaultFalse() {
        testServer.setIsRunning(null);
        when(serverRepository.existsByName(anyString())).thenReturn(false);
        when(serverRepository.save(any(Server.class))).thenReturn(testServer);

        Server result = serverService.createServer(testServer);

        assertFalse(result.getIsRunning());
    }

    @Test
    void getAllServers_ReturnsAllServers() {
        Server server2 = new Server();
        server2.setId(2L);
        server2.setName("server-2");
        server2.setIsRunning(true);

        when(serverRepository.findAll()).thenReturn(Arrays.asList(testServer, server2));

        List<Server> result = serverService.getAllServers();

        assertEquals(2, result.size());
        verify(serverRepository).findAll();
    }

    @Test
    void getServerById_Found_ReturnsServer() {
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));

        Optional<Server> result = serverService.getServerById(1L);

        assertTrue(result.isPresent());
        assertEquals("test-server", result.get().getName());
    }

    @Test
    void getServerById_NotFound_ReturnsEmpty() {
        when(serverRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Server> result = serverService.getServerById(999L);

        assertFalse(result.isPresent());
    }

    @Test
    void getServerByName_Found_ReturnsServer() {
        when(serverRepository.findByName("test-server")).thenReturn(Optional.of(testServer));

        Optional<Server> result = serverService.getServerByName("test-server");

        assertTrue(result.isPresent());
        assertEquals("test-server", result.get().getName());
    }

    @Test
    void renameServer_Success() {
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));
        when(serverRepository.existsByName("new-name")).thenReturn(false);
        when(serverRepository.save(any(Server.class))).thenReturn(testServer);

        Server result = serverService.renameServer(1L, "new-name");

        assertNotNull(result);
        verify(serverRepository).save(testServer);
    }

    @Test
    void renameServer_ServerNotFound_ThrowsException() {
        when(serverRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ServerNotFoundException.class, () -> {
            serverService.renameServer(999L, "new-name");
        });
    }

    @Test
    void renameServer_DuplicateName_ThrowsException() {
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));
        when(serverRepository.existsByName("existing-name")).thenReturn(true);

        assertThrows(ServerAlreadyExistsException.class, () -> {
            serverService.renameServer(1L, "existing-name");
        });
    }

    @Test
    void getServerStatus_Success() {
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));

        Boolean status = serverService.getServerStatus(1L);

        assertFalse(status);
    }

    @Test
    void getServerStatus_NotFound_ThrowsException() {
        when(serverRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ServerNotFoundException.class, () -> {
            serverService.getServerStatus(999L);
        });
    }

    @Test
    void startServer_Success() {
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));
        when(serverRepository.save(any(Server.class))).thenReturn(testServer);

        Server result = serverService.startServer(1L);

        assertTrue(result.getIsRunning());
        verify(serverRepository).save(testServer);
    }

    @Test
    void stopServer_Success() {
        testServer.setIsRunning(true);
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));
        when(serverRepository.save(any(Server.class))).thenReturn(testServer);

        Server result = serverService.stopServer(1L);

        assertFalse(result.getIsRunning());
        verify(serverRepository).save(testServer);
    }

    @Test
    void deleteServer_Success() {
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));

        serverService.deleteServer(1L);

        verify(serverRepository).delete(testServer);
    }

    @Test
    void deleteServer_ServerRunning_ThrowsException() {
        testServer.setIsRunning(true);
        when(serverRepository.findById(1L)).thenReturn(Optional.of(testServer));

        assertThrows(ServerRunningException.class, () -> {
            serverService.deleteServer(1L);
        });

        verify(serverRepository, never()).delete(any(Server.class));
    }

    @Test
    void deleteServer_NotFound_ThrowsException() {
        when(serverRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ServerNotFoundException.class, () -> {
            serverService.deleteServer(999L);
        });
    }

    @Test
    void serverExistsByName_ReturnsTrue() {
        when(serverRepository.existsByName("test-server")).thenReturn(true);

        boolean exists = serverService.serverExistsByName("test-server");

        assertTrue(exists);
    }

    @Test
    void serverExistsByName_ReturnsFalse() {
        when(serverRepository.existsByName("non-existent")).thenReturn(false);

        boolean exists = serverService.serverExistsByName("non-existent");

        assertFalse(exists);
    }
}
