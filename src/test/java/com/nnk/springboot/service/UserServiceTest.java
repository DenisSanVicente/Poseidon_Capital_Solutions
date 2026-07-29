package com.nnk.springboot.service;

import com.nnk.springboot.domain.User;
import com.nnk.springboot.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User user;


    @BeforeEach
    void setUp() {

        user = new User();
        user.setUserId(1);
        user.setUsername("Denis");
        user.setPassword("motdepasse");
        user.setFullname("Denis Full");
        user.setRole("ADMIN");
    }

    @Test
    void shouldSaveUser() {

        // GIVEN
        String rawPassword = "motdepasse";
        String encodedPassword = "encodedPassword";

        when(passwordEncoder.encode(rawPassword))
                .thenReturn(encodedPassword);

        when(userRepository.save(user))
                .thenReturn(user);

        // WHEN
        User result = userService.save(user);

        // THEN
        assertEquals(user, result);
        assertEquals(encodedPassword, result.getPassword());

        verify(passwordEncoder).encode(rawPassword);
        verify(userRepository).save(user);
    }

    @Test
    void shouldFindUserById() {

        // GIVEN
        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        // WHEN
        User result = userService.findById(1);

        // THEN
        assertEquals(user, result);
        verify(userRepository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenUserIdNotFound() {

        // GIVEN
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        // WHEN
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> userService.findById(99)
        );

        // THEN
        assertEquals(
                "Invalid User Id : " + 99,
                exception.getMessage()
        );

        verify(userRepository).findById(99);
    }

    @Test
    void shouldFindAllUsers() {

        // GIVEN
        User secondUser = new User();
        secondUser.setUserId(2);
        secondUser.setUsername("John");
        secondUser.setPassword("newPassword");
        secondUser.setFullname("John Doe");
        secondUser.setRole("USER");

        when(userRepository.findAll()).thenReturn(List.of(user, secondUser));

        // WHEN
        List<User> resultsList = userService.findAll();

        // THEN
        assertEquals(2, resultsList.size());
        assertEquals(user, resultsList.get(0));
        assertEquals(secondUser, resultsList.get(1));

        verify(userRepository).findAll();
    }

    @Test
    void shouldDeleteById() {

        // WHEN
        userService.deleteById(user.getUserId());

        // THEN
        verify(userRepository).deleteById(user.getUserId());
    }
}
