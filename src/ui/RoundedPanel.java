package ui;

import javax.swing.*;
import java.awt.*;

/**
 * JPanel con esquinas redondeadas (para los cuadros de color de pH, temperatura y TDS).
 */
public class RoundedPanel extends JPanel {

    private final int arc;

    public RoundedPanel() {
        this(40);
    }

    public RoundedPanel(int arc) {
        this.arc = arc;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
        g2.dispose();
        super.paintComponent(g);
    }
}
