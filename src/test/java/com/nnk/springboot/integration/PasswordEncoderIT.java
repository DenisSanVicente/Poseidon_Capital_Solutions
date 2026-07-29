package com.nnk.springboot.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class PasswordEncoderIT {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void shouldEncodeAndMatchPassword() {

        // GIVEN
        String rawPassword = "password";

        // WHEN
        String encodedPassword =
                passwordEncoder.encode(rawPassword);

        // THEN
        assertNotEquals(rawPassword, encodedPassword);
        assertTrue(
                passwordEncoder.matches(
                        rawPassword,
                        encodedPassword
                )
        );
    }
}