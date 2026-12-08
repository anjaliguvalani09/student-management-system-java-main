package sms.gui;

import sms.models.Student;
import sms.services.StudentService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class AttendanceDialog extends JDialog {

    public AttendanceDialog(Frame owner, Student student) {
        super(owner, "Mark Attendance", true);

        setSize(400, 230);
        setLocationRelativeTo(owner);
        setResizable(false);

        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        RoundedPanel card = new RoundedPanel(25);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setOpaque(false);

        JLabel title = new JLabel("Mark Attendance", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel dateLabel = new JLabel("Date: " + LocalDate.now());
        dateLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel options = new JPanel();
        options.setOpaque(false);
        JRadioButton present = new JRadioButton("Present");
        JRadioButton absent = new JRadioButton("Absent");
        present.setOpaque(false);
        absent.setOpaque(false);
        ButtonGroup group = new ButtonGroup();
        group.add(present);
        group.add(absent);
        present.setSelected(true);
        options.add(present);
        options.add(absent);

        JButton saveBtn = new JButton("Save");
        saveBtn.setFocusPainted(false);
        saveBtn.setBackground(new Color(0, 141, 210));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
        saveBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBackground(new Color(240, 240, 240));
        cancelBtn.setForeground(Color.DARK_GRAY);
        cancelBtn.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
        cancelBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);

        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(dateLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(options);
        card.add(Box.createVerticalStrut(15));
        card.add(btnPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(card, gbc);

        saveBtn.addActionListener(e -> {
            boolean isPresent = present.isSelected();
            StudentService.addAttendance(student.getId(), LocalDate.now(), isPresent);
            JOptionPane.showMessageDialog(this, "Attendance saved.");
            dispose();
        });

        cancelBtn.addActionListener(e -> dispose());

        setVisible(true);
    }
}
