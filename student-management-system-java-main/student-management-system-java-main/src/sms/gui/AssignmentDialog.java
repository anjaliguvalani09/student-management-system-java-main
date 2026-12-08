package sms.gui;

import sms.models.Student;
import sms.services.StudentService;
import sms.util.Utils;

import javax.swing.*;
import java.awt.*;

public class AssignmentDialog extends JDialog {

    public AssignmentDialog(Frame owner, Student student) {
        super(owner, "Add Assignment", true);

        setSize(450, 250);
        setLocationRelativeTo(owner);
        setResizable(false);

        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        RoundedPanel card = new RoundedPanel(25);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setOpaque(false);

        JLabel title = new JLabel("Add Assignment", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField titleField = new JTextField(20);
        JTextField scoreField = new JTextField(10);

        JPanel row1 = new JPanel(new BorderLayout(5, 5));
        row1.setOpaque(false);
        row1.add(new JLabel("Title:"), BorderLayout.WEST);
        row1.add(titleField, BorderLayout.CENTER);

        JPanel row2 = new JPanel(new BorderLayout(5, 5));
        row2.setOpaque(false);
        row2.add(new JLabel("Score (0-100):"), BorderLayout.WEST);
        row2.add(scoreField, BorderLayout.CENTER);

        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        stylePrimaryButton(saveBtn);
        styleSecondaryButton(cancelBtn);

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);

        card.add(title);
        card.add(Box.createVerticalStrut(15));
        card.add(row1);
        card.add(Box.createVerticalStrut(10));
        card.add(row2);
        card.add(Box.createVerticalStrut(15));
        card.add(btnPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(card, gbc);

        saveBtn.addActionListener(e -> {
            String t = titleField.getText().trim();
            double score = Utils.parseDoubleSafe(scoreField.getText());
            if (t.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter title.");
                return;
            }
            StudentService.addAssignment(student.getId(), t, score);
            JOptionPane.showMessageDialog(this, "Assignment saved.");
            dispose();
        });

        cancelBtn.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void stylePrimaryButton(JButton b) {
        b.setFocusPainted(false);
        b.setBackground(new Color(0, 141, 210));
        b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
    }

    private void styleSecondaryButton(JButton b) {
        b.setFocusPainted(false);
        b.setBackground(new Color(240, 240, 240));
        b.setForeground(Color.DARK_GRAY);
        b.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
    }
}
