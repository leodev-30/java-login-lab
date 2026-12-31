package com.aprendizaje.loginlab;

import com.aprendizaje.loginlab.repository.InMemoryUserRepository;
import com.aprendizaje.loginlab.repository.UserRepository;
import com.aprendizaje.loginlab.security.Md5PasswordHasher;
import com.aprendizaje.loginlab.security.PasswordHasher;
import com.aprendizaje.loginlab.service.AuthService;
import com.aprendizaje.loginlab.view.LoginFrame;
import com.aprendizaje.loginlab.validation.LoginInputValidator;
import java.awt.EventQueue;

public class Main {

    public static void main(String[] args) {
        UserRepository repository = new InMemoryUserRepository();
        PasswordHasher hasher = new Md5PasswordHasher();
        LoginInputValidator validator = new LoginInputValidator();
        AuthService authService = new AuthService(repository, hasher, validator);

        EventQueue.invokeLater(() -> {
            LoginFrame frame = new LoginFrame(authService);
            frame.setVisible(true);
        });
    }
}
