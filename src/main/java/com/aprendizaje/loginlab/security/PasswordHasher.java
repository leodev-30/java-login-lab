package com.aprendizaje.loginlab.security;

public interface PasswordHasher {

    String hash(char[] password);

    void verify(char[] password, String expectedHash);
    
} 
