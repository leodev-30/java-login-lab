package com.aprendizaje.loginlab.security;

public interface PasswordHasher {

    String hash(char[] password);

    boolean verify(char[] password, String expectedHash);
    
} 
