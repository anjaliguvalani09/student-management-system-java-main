package sms.gui;

import sms.services.AuthService;
import sms.models.User;
import sms.models.Student;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField userField = new JTextField(18);
    private JPasswordField passField = new JPasswordField(18);

    public LoginFrame() {
        super("Anish Kumar Singh - Performance Analysis - Login");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        // Gradient background
        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        // Center card
        RoundedPanel card = new RoundedPanel(30);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 30, 25, 30));
        card.setOpaque(false);

        // Title icon + text
        JLabel iconLabel = new JLabel("👤", SwingConstants.CENTER);
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 30));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel("Sign In", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0));

        // Username field with label
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel userPanel = new JPanel(new BorderLayout(5, 5));
        userPanel.setOpaque(false);
        userPanel.add(new JLabel("👤 "), BorderLayout.WEST);
        userField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        userPanel.add(userField, BorderLayout.CENTER);

        // Password field with label
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel passPanel = new JPanel(new BorderLayout(5, 5));
        passPanel.setOpaque(false);
        passPanel.add(new JLabel("🔒 "), BorderLayout.WEST);
        passField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passPanel.add(passField, BorderLayout.CENTER);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginButton.setBackground(new Color(0, 141, 210));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Small link to register
        JButton signupLink = new JButton("Create new account");
        signupLink.setBorderPainted(false);
        signupLink.setContentAreaFilled(false);
        signupLink.setFocusPainted(false);
        signupLink.setForeground(new Color(0, 120, 190));
        signupLink.setFont(new Font("SansSerif", Font.PLAIN, 12));
        signupLink.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Layout inside card
        card.add(iconLabel);
        card.add(titleLabel);

        card.add(userLabel);
        card.add(Box.createVerticalStrut(3));
        card.add(userPanel);
        card.add(Box.createVerticalStrut(10));

        card.add(passLabel);
        card.add(Box.createVerticalStrut(3));
        card.add(passPanel);
        card.add(Box.createVerticalStrut(15));

        card.add(loginButton);
        card.add(Box.createVerticalStrut(10));
        card.add(signupLink);

        // Add card to center of background
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(card, gbc);

        // Actions
        loginButton.addActionListener(e -> doLogin());
        signupLink.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        setVisible(true);
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword());

        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password.");
            return;
        }

        User user = AuthService.login(u, p);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid credentials");
            return;
        }

        JOptionPane.showMessageDialog(this, "Welcome " + user.getUsername());

        if (user.isAdmin()) {
            new AdminDashboard(user);
        } else {
            new StudentDashboard((Student) user);
        }
        dispose();
    }
}
