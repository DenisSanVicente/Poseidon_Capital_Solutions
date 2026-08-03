package com.nnk.springboot.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

class PasswordGeneratorTest {

    @Test
    void generatePassword() {

        PasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println(
                encoder.encode("motdepasseadmin")
        );
    }
}