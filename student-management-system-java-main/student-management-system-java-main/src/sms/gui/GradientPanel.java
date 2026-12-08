package sms.gui;

import javax.swing.*;
import java.awt.*;

/**
 * Panel with a soft light blue/yellow gradient background.
 */
public class GradientPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Top-left: light yellow, bottom-right: light blue
        Color c1 = new Color(255, 255, 255);
        Color c2 = new Color(210, 230, 255);
        Color c3 = new Color(140, 200, 255);

        // Vertical gradient first
        GradientPaint gp1 = new GradientPaint(0, 0, c1, 0, h, c2);
        g2.setPaint(gp1);
        g2.fillRect(0, 0, w, h);

        // Diagonal overlay for nicer effect
        GradientPaint gp2 = new GradientPaint(0, 0, new Color(255, 255, 255, 0),
                                              w, h, c3);
        g2.setPaint(gp2);
        g2.fillRect(0, 0, w, h);

        g2.dispose();
    }
}
