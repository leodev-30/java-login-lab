package com.aprendizaje.loginlab.repository;

import com.aprendizaje.loginlab.model.UserAccount;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUserRepository implements UserRepository {

    private final Map<String, UserAccount> userByUsername = new ConcurrentHashMap<>();

    @Override
    public Optional<UserAccount> findByUsername(String username) {
        if (username == null || username.isBlank()) {
            return Optional.empty();
        }

        String userNormalizado = normalizeString(username);

        return Optional.ofNullable(userByUsername.get(userNormalizado));

    }

    @Override
    public void save(UserAccount userAccount) {
        Objects.requireNonNull(userAccount, "La cuenta no puede ser nula");

        String username = userAccount.getUsername();

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("El nombre del usuario no puede ser vacio");
        }

        String usernameNormalizado = normalizeString(username);

        userByUsername.put(usernameNormalizado, userAccount);


    }

    private String normalizeString(String name) {
        Objects.requireNonNull(name, "El nombre No puede ser nulo");
        return name.trim().toLowerCase(Locale.ROOT);
    }

}
