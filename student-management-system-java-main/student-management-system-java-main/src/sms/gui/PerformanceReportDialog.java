package sms.gui;

import javax.swing.*;
import java.awt.*;

public class PerformanceReportDialog extends JDialog {

    public PerformanceReportDialog(Frame owner, String report) {
        super(owner, "Performance Report", true);

        setSize(500, 350);
        setLocationRelativeTo(owner);
        setResizable(false);

        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        RoundedPanel card = new RoundedPanel(25);
        card.setLayout(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        card.setOpaque(false);

        JLabel title = new JLabel("Performance Report", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        card.add(title, BorderLayout.NORTH);

        JTextArea ta = new JTextArea(report);
        ta.setEditable(false);
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(ta);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        card.add(scroll, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.setFocusPainted(false);
        closeBtn.setBackground(new Color(0, 141, 210));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        closeBtn.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
        closeBtn.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.add(closeBtn);
        card.add(bottom, BorderLayout.SOUTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(card, gbc);

        setVisible(true);
    }
}
