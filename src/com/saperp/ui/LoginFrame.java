package com.saperp.ui;

import com.saperp.modules.security.AuthService;
import com.saperp.modules.security.User;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField userField;
    private JPasswordField passField;
    private AuthService authService;

    public LoginFrame() {
        authService = new AuthService();
        setTitle("SAP ERP - Login");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main container
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(240, 240, 240));

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(60, 100, 140));
        headerPanel.setPreferredSize(new Dimension(500, 100));
        JLabel titleLabel = new JLabel("SAP ERP System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Center panel with form
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(null); // Absolute positioning
        centerPanel.setBackground(new Color(240, 240, 240));
        centerPanel.setPreferredSize(new Dimension(500, 350));

        // Username label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        userLabel.setBounds(80, 40, 100, 30);
        centerPanel.add(userLabel);

        // Username field
        userField = new JTextField();
        userField.setFont(new Font("Arial", Font.PLAIN, 16));
        userField.setBounds(190, 40, 220, 35);
        centerPanel.add(userField);

        // Password label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        passLabel.setBounds(80, 95, 100, 30);
        centerPanel.add(passLabel);

        // Password field
        passField = new JPasswordField();
        passField.setFont(new Font("Arial", Font.PLAIN, 16));
        passField.setBounds(190, 95, 220, 35);
        passField.addActionListener(e -> performLogin());
        centerPanel.add(passField);

        // Login button
        JButton loginButton = new JButton("Log In");
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(new Color(60, 100, 140));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBounds(175, 160, 150, 45);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(e -> performLogin());
        centerPanel.add(loginButton);

        // Info label
        JLabel infoLabel = new JLabel("<html><center><i>Default credentials:<br>admin / admin123</i></center></html>");
        infoLabel.setForeground(Color.GRAY);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoLabel.setBounds(150, 230, 200, 50);
        centerPanel.add(infoLabel);

        // Add to container
        container.add(headerPanel, BorderLayout.NORTH);
        container.add(centerPanel, BorderLayout.CENTER);

        add(container);

        // Request focus on username field
        SwingUtilities.invokeLater(() -> {
            userField.requestFocusInWindow();
        });
    }

    private void performLogin() {
        String user = userField.getText().trim();
        String pass = new String(passField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        User loggedUser = authService.login(user, pass);

        if (loggedUser != null) {
            new MainDashboard(loggedUser).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Credentials", "Error", JOptionPane.ERROR_MESSAGE);
            passField.setText("");
        }
    }
}
