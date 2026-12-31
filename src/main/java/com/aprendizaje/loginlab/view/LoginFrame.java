package com.aprendizaje.loginlab.view;

import com.aprendizaje.loginlab.service.AuthResult;
import com.aprendizaje.loginlab.service.AuthService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginFrame extends JFrame {

    private final AuthService authService;
    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JLabel statusLabel;

    public LoginFrame(AuthService authService) {
        super("loginlab - Acceso");
        this.authService = authService;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 220);
        setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Usuario:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        usernameField = new JTextField(18);
        formPanel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Contraseña:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        passwordField = new JPasswordField(18);
        formPanel.add(passwordField, gbc);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton registerButton = new JButton("Registrar");
        JButton loginButton = new JButton("Ingresar");
        buttonsPanel.add(registerButton);
        buttonsPanel.add(loginButton);

        statusLabel = new JLabel("Ingresa o registra un usuario en memoria.", SwingConstants.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 12, 12, 12));

        add(formPanel, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);

        JPanel bottomContainer = new JPanel(new BorderLayout());
        bottomContainer.add(buttonsPanel, BorderLayout.NORTH);
        bottomContainer.add(statusLabel, BorderLayout.SOUTH);
        add(bottomContainer, BorderLayout.SOUTH);

        loginButton.addActionListener(e -> handleLogin());
        registerButton.addActionListener(e -> handleRegister());
        getRootPane().setDefaultButton(loginButton);
    }

    private void handleLogin() {
        String username = usernameField.getText();
        char[] password = passwordField.getPassword();
        try {
            AuthResult result = authService.authenticate(username, password);
            statusLabel.setText(result.message());
            if (result.success()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Sesión iniciada como: " + result.username(),
                        "Acceso correcto",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } finally {
            Arrays.fill(password, '\0');
            passwordField.setText("");
        }
    }

    private void handleRegister() {
        String username = usernameField.getText();
        char[] password = passwordField.getPassword();
        try {
            authService.register(username, password);
            statusLabel.setText("Usuario registrado en memoria.");
            JOptionPane.showMessageDialog(
                    this,
                    "Cuenta creada. Ya puedes iniciar sesión.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IllegalArgumentException ex) {
            statusLabel.setText(ex.getMessage());
        } finally {
            Arrays.fill(password, '\0');
            passwordField.setText("");
        }
    }
}

