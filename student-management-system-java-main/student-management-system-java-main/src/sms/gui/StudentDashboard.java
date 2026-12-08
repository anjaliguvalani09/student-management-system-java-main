package sms.gui;

import sms.models.Student;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {

    private final Student student;

    public StudentDashboard(Student student) {
        super("Anish Kumar Singh - Performance Analysis - Student");

        this.student = student;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        RoundedPanel card = new RoundedPanel(30);
        card.setLayout(new BorderLayout(20, 20));
        card.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        card.setOpaque(false);

        // header
        JLabel title = new JLabel("Welcome, " + student.getUsername(), SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        JLabel sub = new JLabel("Student Dashboard", SwingConstants.LEFT);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.NORTH);
        header.add(sub, BorderLayout.SOUTH);
        card.add(header, BorderLayout.NORTH);

        // center: actions
        JPanel center = new JPanel(new GridLayout(2, 2, 10, 10));
        center.setOpaque(false);

        JButton attendanceBtn = new JButton("Mark Attendance");
        JButton assignmentBtn = new JButton("Add Assignment");
        JButton labBtn = new JButton("Add Lab");
        JButton examBtn = new JButton("Add Exam");

        stylePrimaryButton(attendanceBtn);
        stylePrimaryButton(assignmentBtn);
        stylePrimaryButton(labBtn);
        stylePrimaryButton(examBtn);

        center.add(attendanceBtn);
        center.add(assignmentBtn);
        center.add(labBtn);
        center.add(examBtn);

        card.add(center, BorderLayout.CENTER);

        // bottom: report + logout
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        JButton reportBtn = new JButton("View Performance Report");
        stylePrimaryButton(reportBtn);

        JButton logoutBtn = new JButton("Logout");
        styleSecondaryButton(logoutBtn);

        JPanel rightButtons = new JPanel();
        rightButtons.setOpaque(false);
        rightButtons.add(reportBtn);
        rightButtons.add(logoutBtn);

        bottom.add(rightButtons, BorderLayout.EAST);

        card.add(bottom, BorderLayout.SOUTH);

        // add card to background
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(card, gbc);

        // actions
        attendanceBtn.addActionListener(e -> new AttendanceDialog(this, student));
        assignmentBtn.addActionListener(e -> new AssignmentDialog(this, student));
        labBtn.addActionListener(e -> new LabDialog(this, student));
        examBtn.addActionListener(e -> new ExamDialog(this, student));

        reportBtn.addActionListener(e -> {
            String report = sms.services.PerformanceAnalyzer.generateReport(student.getId());
            new PerformanceReportDialog(this, report);
        });

        logoutBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    private void stylePrimaryButton(JButton b) {
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBackground(new Color(0, 141, 210));
        b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
    }

    private void styleSecondaryButton(JButton b) {
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.PLAIN, 13));
        b.setBackground(new Color(240, 240, 240));
        b.setForeground(Color.DARK_GRAY);
        b.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }
}
