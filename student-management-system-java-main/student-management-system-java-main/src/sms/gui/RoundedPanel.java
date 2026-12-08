package sms.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * A panel with rounded corners and optional semi-transparent background,
 * used as the central "glass card".
 */
public class RoundedPanel extends JPanel {

    private int cornerRadius = 30;
    private Color backgroundColor = new Color(255, 255, 255, 220); // glassy white

    public RoundedPanel(int radius) {
        this.cornerRadius = radius;
        setOpaque(false);
    }

    public RoundedPanel(int radius, Color bg) {
        this.cornerRadius = radius;
        this.backgroundColor = bg;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Shape round = new RoundRectangle2D.Float(
                0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        g2.setColor(backgroundColor);
        g2.fill(round);

        g2.dispose();
        super.paintComponent(g);
    }
}
