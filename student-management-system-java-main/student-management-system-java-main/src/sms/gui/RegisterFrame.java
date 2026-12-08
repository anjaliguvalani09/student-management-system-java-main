package sms.gui;

import sms.services.AuthService;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField userField = new JTextField(18);
    private JPasswordField passField = new JPasswordField(18);
    private JPasswordField confirmField = new JPasswordField(18);

    public RegisterFrame() {
        super("Anish Kumar Singh - Performance Analysis - Register");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        RoundedPanel card = new RoundedPanel(30);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 30, 25, 30));
        card.setOpaque(false);

        JLabel iconLabel = new JLabel("👤", SwingConstants.CENTER);
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 30));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel("Create Account", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0));

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel userPanel = new JPanel(new BorderLayout(5, 5));
        userPanel.setOpaque(false);
        userPanel.add(new JLabel("👤 "), BorderLayout.WEST);
        userField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        userPanel.add(userField, BorderLayout.CENTER);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel passPanel = new JPanel(new BorderLayout(5, 5));
        passPanel.setOpaque(false);
        passPanel.add(new JLabel("🔒 "), BorderLayout.WEST);
        passField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passPanel.add(passField, BorderLayout.CENTER);

        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm Password");
        confirmLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel confirmPanel = new JPanel(new BorderLayout(5, 5));
        confirmPanel.setOpaque(false);
        confirmPanel.add(new JLabel("🔒 "), BorderLayout.WEST);
        confirmField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        confirmPanel.add(confirmField, BorderLayout.CENTER);

        // Buttons
        JButton registerButton = new JButton("Create Account");
        registerButton.setFocusPainted(false);
        registerButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        registerButton.setBackground(new Color(0, 141, 210));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton backToLogin = new JButton("Back to Login");
        backToLogin.setBorderPainted(false);
        backToLogin.setContentAreaFilled(false);
        backToLogin.setFocusPainted(false);
        backToLogin.setForeground(new Color(0, 120, 190));
        backToLogin.setFont(new Font("SansSerif", Font.PLAIN, 12));
        backToLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Layout inside card
        card.add(iconLabel);
        card.add(titleLabel);

        card.add(userLabel);
        card.add(Box.createVerticalStrut(3));
        card.add(userPanel);
        card.add(Box.createVerticalStrut(8));

        card.add(passLabel);
        card.add(Box.createVerticalStrut(3));
        card.add(passPanel);
        card.add(Box.createVerticalStrut(8));

        card.add(confirmLabel);
        card.add(Box.createVerticalStrut(3));
        card.add(confirmPanel);
        card.add(Box.createVerticalStrut(15));

        card.add(registerButton);
        card.add(Box.createVerticalStrut(10));
        card.add(backToLogin);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(card, gbc);

        // Actions
        registerButton.addActionListener(e -> doRegister());
        backToLogin.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    private void doRegister() {
        String u = userField.getText().trim();
        String p1 = new String(passField.getPassword());
        String p2 = new String(confirmField.getPassword());

        if (u.isEmpty() || p1.isEmpty() || p2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }
        if (!p1.equals(p2)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.");
            return;
        }

        boolean ok = AuthService.registerStudent(u, p1);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Account created. You can now log in.");
            new LoginFrame();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed (username may exist).");
        }
    }
}
