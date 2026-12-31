package com.aprendizaje.loginlab.service;

import com.aprendizaje.loginlab.model.UserAccount;
import com.aprendizaje.loginlab.repository.UserRepository;
import com.aprendizaje.loginlab.security.PasswordHasher;
import com.aprendizaje.loginlab.validation.LoginInputValidator;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class AuthService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final LoginInputValidator inputValidator;



    public AuthService(
            UserRepository userRepository,
            PasswordHasher passwordHasher,
            LoginInputValidator inputValidator) {
        this.userRepository = Objects.requireNonNull(userRepository, "userRepository no puede ser nulo");
        this.passwordHasher = Objects.requireNonNull(passwordHasher, "passwordHasher no puede ser nulo");
        this.inputValidator = Objects.requireNonNull(inputValidator, "inputValidator no puede ser nulo");
    }

    public AuthResult authenticate(String username, char[] password) {
        try {

            try {
                inputValidator.validateCredentials(username, password);
            } catch (IllegalArgumentException e) {
                return new AuthResult(false, "Credenciales inválidas.", null);
            }

            Optional<UserAccount> userOptional = userRepository.findByUsername(username);
            if (userOptional.isEmpty()) {

                return new AuthResult(false, "Credenciales inválidas.", null);
            }

            UserAccount account = userOptional.orElseThrow(
                    () -> new IllegalArgumentException("Credenciales inválidas."));

            boolean veriHash = passwordHasher.verify(password, account.getPasswordHash());
            if (!veriHash) {
                return new AuthResult(false, "Credenciales inválidas.", null);
            }

            account.updateLastLogin(LocalDateTime.now());

            return new AuthResult(true, "EXITO", account.getUsername());
        }

        finally {
            if (password != null) {
                Arrays.fill(password, '\0');
            }
        }
    }

    public void register(String username, char[] password) {

        try {
            inputValidator.validateCredentials(username, password);

            if (userRepository.findByUsername(username).isPresent()) {
                throw new IllegalArgumentException("El nombre de usuario ya está registrado.");
            }

            String passwordHash = passwordHasher.hash(password);
            String normalizedUsername = username.trim();
            String ids = UUID.randomUUID().toString();
            UserAccount newAccount = new UserAccount(ids, normalizedUsername, passwordHash, null);
            userRepository.save(newAccount);
        } finally {
            if (password != null) {
                Arrays.fill(password, '\0');
            }
        }

    }
}