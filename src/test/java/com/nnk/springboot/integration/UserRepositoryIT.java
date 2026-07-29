package com.nnk.springboot.integration;

import com.nnk.springboot.domain.User;
import com.nnk.springboot.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class UserRepositoryIT {

    @Autowired
    private UserRepository userRepository;

    private User user;


    @BeforeEach
    void setUp() {

        user = new User();

        user.setUsername("Denis");
        user.setPassword("motdepasse");
        user.setFullname("Denis Test");
        user.setRole("USER");
    }

    @Test
    void shouldSaveUser() {

        // GIVEN

        // WHEN
        User savedUser = userRepository.save(user);

        // THEN
        assertNotNull(savedUser.getUserId());
        assertEquals("Denis", savedUser.getUsername());
        assertEquals("motdepasse", savedUser.getPassword());
        assertEquals("Denis Test", savedUser.getFullname());
        assertEquals("USER", savedUser.getRole());
    }

    @Test
    void shouldFindUserById() {

        // GIVEN
        User savedUser = userRepository.save(user);
        Integer id = savedUser.getUserId();

        // WHEN
        Optional<User> result = userRepository.findById(id);

        // THEN
        assertTrue(result.isPresent());
        assertEquals(savedUser.getUserId(), result.get().getUserId());
    }

    @Test
    void shouldReturnAllUsers() {

        // GIVEN

        long initialCount = userRepository.count();

        User secondUser = new User();
        secondUser.setUsername("John");
        secondUser.setPassword("motdepasse2");
        secondUser.setFullname("John Doe");
        secondUser.setRole("NEW USER");

        userRepository.saveAll(List.of(user, secondUser));

        // WHEN
        List<User> resultsList = userRepository.findAll();

        // THEN
        assertEquals(initialCount + 2, resultsList.size());
    }

    @Test
    void shouldFindUserByUsername() {

        // GIVEN
        User savedUser = userRepository.save(user);

        // WHEN
        Optional<User> result = userRepository.findByUsername("Denis");

        // THEN
        assertTrue(result.isPresent());
        assertEquals("Denis", result.get().getUsername());
    }

    @Test
    void shouldUpdateUser() {

        // GIVEN
        User savedUser = userRepository.save(user);

        savedUser.setUsername("Bill");
        savedUser.setPassword("passedemot");
        savedUser.setFullname("Bill Doe");
        savedUser.setRole("ADMIN");

        // WHEN
        userRepository.save(savedUser);

        User updatedUser = userRepository
                .findById(savedUser.getUserId())
                .orElseThrow();

        // THEN
        assertEquals("Bill", updatedUser.getUsername());
        assertEquals("passedemot", updatedUser.getPassword());
        assertEquals("Bill Doe", updatedUser.getFullname());
        assertEquals("ADMIN", updatedUser.getRole());
    }

    @Test
    void shouldDeleteUser() {

        // GIVEN
        User savedUser = userRepository.save(user);
        Integer id = savedUser.getUserId();
        assertTrue(userRepository.existsById(id));

        // WHEN
        userRepository.deleteById(id);

        // THEN
        assertFalse(userRepository.existsById(id));
    }
}
