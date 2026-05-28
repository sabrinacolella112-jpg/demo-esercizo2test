package com.example.demo_esercizo2test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void testSave() {
        UserEntity u = new UserEntity("Mario", "Rossi", "mario@test.it");
        UserEntity saved = userService.save(u);
        assertNotNull(saved.getId());
        assertEquals("Mario", saved.getName());
    }

    @Test
    void testFindAll() {
        userRepository.save(new UserEntity("Mario", "Rossi", "mario@test.it"));
        userRepository.save(new UserEntity("Luigi", "Verdi", "luigi@test.it"));
        assertEquals(2, userService.findAll().size());
    }

    @Test
    void testFindById() {
        UserEntity saved = userRepository.save(new UserEntity("Mario", "Rossi", "mario@test.it"));
        UserEntity found = userService.findById(saved.getId());
        assertEquals("Mario", found.getName());
    }

    @Test
    void testFindByIdNotFound() {
        UserEntity found = userService.findById(999L);
        assertNull(found);
    }

    @Test
    void testUpdate() {
        UserEntity saved = userRepository.save(new UserEntity("Mario", "Rossi", "mario@test.it"));
        UserEntity updated = userService.update(saved.getId(), new UserEntity("Luca", "Rossi", "luca@test.it"));
        assertEquals("Luca", updated.getName());
    }

    @Test
    void testDelete() {
        UserEntity saved = userRepository.save(new UserEntity("Mario", "Rossi", "mario@test.it"));
        assertTrue(userService.delete(saved.getId()));
        assertNull(userService.findById(saved.getId()));
    }
}