package com.aprendizaje.loginlab.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class UserAccount {

    private final String id;
    private final String username;
    private final String passwordHash;
    private LocalDateTime lastLoginAt;

    public UserAccount(String id, String username, String passwordHash, LocalDateTime lastLoginAt) {

        this.id = requireNonBlank(id, "id");
        this.username = requireNonBlank(username, "username").trim();
        this.passwordHash = requireNonBlank(passwordHash, "passwordHash");
        this.lastLoginAt = lastLoginAt;

    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El campo '" + fieldName + "' no puede estar nulo o vacío.");
        }
        return value;
    }

     public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public LocalDateTime getLastLoginAt() {
        return lastLoginAt;
    }

    public void updateLastLogin(LocalDateTime newLoginAt) {
        this.lastLoginAt = Objects.requireNonNull(newLoginAt, "La fecha de último acceso no puede ser nula.");
    }

}