package com.aprendizaje.loginlab.validation;

public class LoginInputValidator {
    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final int MAX_USERNAME_LENGTH = 50;

    public void validateUsername(String username) {

        if (username == null || username.isBlank()) {

            throw new IllegalArgumentException("Error el usuario es vacio");

        }

        String usertrim = username.trim();

        if (usertrim.length() > MAX_USERNAME_LENGTH) {

            throw new IllegalArgumentException("Error: Fuera del limite de tamaño.");
        }

    }

    public void validatePassword(char[] password) {

        if (password == null || password.length < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException("La contraseña debe tener al menos " + MIN_PASSWORD_LENGTH);
        }

    }

    public void validateCredentials(String username, char[] password) {
        // TODO 3: Reutiliza validateUsername y validatePassword.
        validateUsername(username);
        validatePassword(password);

    }
}
