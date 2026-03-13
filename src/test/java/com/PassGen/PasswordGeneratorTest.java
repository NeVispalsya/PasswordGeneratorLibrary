package com.PassGen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordGeneratorTest {

    @Test
    void generatePassword() {
        String password = PasswordGenerator.generatePassword(10);
        assertEquals(10, password.length());
    }
    @Test
    void testPasswordNotNull(){
        String password = PasswordGenerator.generatePassword(10);
        assertNotNull(password);
    }
    @Test
    void testPasswordRandomness(){
        String password1 = PasswordGenerator.generatePassword(10);
        String password2 = PasswordGenerator.generatePassword(10);
        assertNotEquals(password1,password2);
    }
}