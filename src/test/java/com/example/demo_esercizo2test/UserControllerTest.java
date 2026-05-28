package com.example.demo_esercizo2test;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
@ActiveProfiles("test")
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void testCreate() throws Exception {
        UserEntity u = new UserEntity("Mario", "Rossi", "mario@test.it");

        mockMvc.perform(post("/utenti")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(u)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Mario"));
    }

    @Test
    void testGetAll() throws Exception {
        userRepository.save(new UserEntity("Mario", "Rossi", "mario@test.it"));

        mockMvc.perform(get("/utenti"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void testGetById() throws Exception {
        UserEntity saved = userRepository.save(new UserEntity("Luigi", "Verdi", "luigi@test.it"));

        mockMvc.perform(get("/utenti/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Luigi"));
    }

    @Test
    void testGetByIdNotFound() throws Exception {
        mockMvc.perform(get("/utenti/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdate() throws Exception {
        UserEntity saved = userRepository.save(new UserEntity("Luigi", "Verdi", "luigi@test.it"));
        UserEntity updated = new UserEntity("Luca", "Verdi", "luca@test.it");

        mockMvc.perform(put("/utenti/" + saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Luca"));
    }

    @Test
    void testDelete() throws Exception {
        UserEntity saved = userRepository.save(new UserEntity("Mario", "Rossi", "mario@test.it"));

        mockMvc.perform(delete("/utenti/" + saved.getId()))
                .andExpect(status().isNoContent());
    }
}