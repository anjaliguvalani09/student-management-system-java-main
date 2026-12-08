package sms.gui;

import sms.models.User;
import sms.services.StudentService;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private User admin;
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> studentList = new JList<>(listModel);

    public AdminDashboard(User admin) {
        super("Anish Kumar Singh - Performance Analysis - Admin");

        this.admin = admin;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        RoundedPanel card = new RoundedPanel(30);
        card.setLayout(new BorderLayout(15, 15));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setOpaque(false);

        // Header
        JLabel title = new JLabel("Admin Dashboard", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel sub = new JLabel("Logged in as: " + admin.getUsername(), SwingConstants.LEFT);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.NORTH);
        header.add(sub, BorderLayout.SOUTH);

        card.add(header, BorderLayout.NORTH);

        // Center: list of students
        studentList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(studentList);
        scroll.setBorder(BorderFactory.createTitledBorder("Students"));
        card.add(scroll, BorderLayout.CENTER);

        // Buttons at bottom
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);

        JButton refreshBtn = new JButton("Refresh");
        JButton viewReportBtn = new JButton("View Report");
        JButton logoutBtn = new JButton("Logout");

        stylePrimaryButton(viewReportBtn);
        styleSecondaryButton(refreshBtn);
        styleSecondaryButton(logoutBtn);

        btnPanel.add(refreshBtn);
        btnPanel.add(viewReportBtn);
        btnPanel.add(logoutBtn);

        card.add(btnPanel, BorderLayout.SOUTH);

        // add card to center
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(card, gbc);

        // actions
        refreshBtn.addActionListener(e -> loadStudents());
        logoutBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        viewReportBtn.addActionListener(e -> {
            int index = studentList.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Select a student first.");
                return;
            }
            String str = studentList.getSelectedValue(); // "username (id)"
            String id = str.substring(str.indexOf("(") + 1, str.indexOf(")"));
            String report = sms.services.PerformanceAnalyzer.generateReport(id);
            new PerformanceReportDialog(this, report);
        });

        loadStudents();
        setVisible(true);
    }

    private void loadStudents() {
        listModel.clear();
        var list = StudentService.listStudents();
        for (var s : list) {
            listModel.addElement(s[1] + " (" + s[0] + ")");
        }
    }

    private void stylePrimaryButton(JButton b) {
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBackground(new Color(0, 141, 210));
        b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
    }

    private void styleSecondaryButton(JButton b) {
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.PLAIN, 13));
        b.setBackground(new Color(240, 240, 240));
        b.setForeground(Color.DARK_GRAY);
        b.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
    }
}
