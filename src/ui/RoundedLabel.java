package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * JLabel con fondo (semitransparente) y esquinas redondeadas.
 */
public class RoundedLabel extends JLabel {

    private final int arc;

    public RoundedLabel() {
        this(40);
    }

    public RoundedLabel(int arc) {
        this.arc = arc;
        // false para que Swing no pinte el fondo rectangular; lo pintamos nosotros
        setOpaque(false);
        setBorder(new EmptyBorder(25, 40, 25, 40));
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
