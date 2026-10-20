package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class DrawPanel extends JPanel {

    private final ParkScene scene = new ParkScene();

    public DrawPanel() {
        setPreferredSize(new Dimension(ParkScene.W, ParkScene.H));

        Timer timer = new Timer(30, e -> {
            scene.update();
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        scene.draw(g2);
        g2.dispose();
    }
}