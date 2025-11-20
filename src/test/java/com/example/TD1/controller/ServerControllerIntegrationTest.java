package com.example.TD1.controller;

import com.example.TD1.exception.ServerAlreadyExistsException;
import com.example.TD1.exception.ServerNotFoundException;
import com.example.TD1.exception.ServerRunningException;
import com.example.TD1.model.Server;
import com.example.TD1.service.ServerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ServerController.class)
class ServerControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ServerService serverService;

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
    void createServer_Success_Returns201() throws Exception {
        when(serverService.createServer(any(Server.class))).thenReturn(testServer);

        mockMvc.perform(post("/api/servers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testServer)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("test-server"));
    }

    @Test
    void createServer_DuplicateName_Returns409() throws Exception {
        when(serverService.createServer(any(Server.class)))
                .thenThrow(new ServerAlreadyExistsException("test-server"));

        mockMvc.perform(post("/api/servers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testServer)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Conflict"))
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void createServer_InvalidName_Returns400() throws Exception {
        Server invalidServer = new Server();
        invalidServer.setName("ab"); // Too short
        invalidServer.setIsRunning(false);

        mockMvc.perform(post("/api/servers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidServer)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Error"));
    }

    @Test
    void getServerById_Success_Returns200() throws Exception {
        when(serverService.getServerById(1L)).thenReturn(Optional.of(testServer));

        mockMvc.perform(get("/api/servers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("test-server"));
    }

    @Test
    void getServerById_NotFound_Returns404() throws Exception {
        when(serverService.getServerById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/servers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void getAllServers_Success_Returns200() throws Exception {
        when(serverService.getAllServers()).thenReturn(Arrays.asList(testServer));

        mockMvc.perform(get("/api/servers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("test-server"));
    }

    @Test
    void renameServer_Success_Returns200() throws Exception {
        testServer.setName("renamed-server");
        when(serverService.renameServer(1L, "renamed-server")).thenReturn(testServer);

        mockMvc.perform(put("/api/servers/1/rename")
                .param("newName", "renamed-server"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("renamed-server"));
    }

    @Test
    void renameServer_DuplicateName_Returns409() throws Exception {
        when(serverService.renameServer(anyLong(), anyString()))
                .thenThrow(new ServerAlreadyExistsException("renamed-server"));

        mockMvc.perform(put("/api/servers/1/rename")
                .param("newName", "renamed-server"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Conflict"));
    }

    @Test
    void startServer_Success_Returns200() throws Exception {
        testServer.setIsRunning(true);
        when(serverService.startServer(1L)).thenReturn(testServer);

        mockMvc.perform(post("/api/servers/1/start"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isRunning").value(true));
    }

    @Test
    void stopServer_Success_Returns200() throws Exception {
        when(serverService.stopServer(1L)).thenReturn(testServer);

        mockMvc.perform(post("/api/servers/1/stop"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isRunning").value(false));
    }

    @Test
    void deleteServer_Success_Returns204() throws Exception {
        mockMvc.perform(delete("/api/servers/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteServer_ServerRunning_Returns400() throws Exception {
        doThrow(new ServerRunningException("test-server"))
                .when(serverService).deleteServer(1L);

        mockMvc.perform(delete("/api/servers/1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void deleteServer_NotFound_Returns404() throws Exception {
        doThrow(new ServerNotFoundException(1L))
                .when(serverService).deleteServer(999L);

        mockMvc.perform(delete("/api/servers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }
}
