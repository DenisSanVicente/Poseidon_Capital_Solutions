package com.nnk.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordEncodeTest {

    @Test
    void shouldEncodePassword() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "password";
        String encodedPassword = encoder.encode(password);

        assertTrue(encoder.matches(password, encodedPassword));
    }
}