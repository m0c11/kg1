package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.*;
import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {
    private final ParkScene scene;
    private final UpdateManager updates;

    public DrawPanel(ParkScene scene) {
        this.scene = scene;
        setPreferredSize(new Dimension(ParkScene.W, ParkScene.H));
        setBackground(SceneColors.DARK);
        updates = new UpdateManager(dt -> {
            scene.update(dt);
            repaint();
        });
        registerKeyboardAction(e -> updates.togglePause(),
                KeyStroke.getKeyStroke("SPACE"), WHEN_IN_FOCUSED_WINDOW);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        updates.start();
    }

    @Override
    public void removeNotify() {
        updates.stop();
        super.removeNotify();
    }

    private ScreenConverter converter() {
        return new ScreenConverterSimpleImpl(scene.getSize(), getWidth(), getHeight());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Graphics2D copy = (Graphics2D) g.create();
        try {
            copy.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            ScreenConverter sc = converter();
            copy.clipRect(sc.x(0), sc.y(0), sc.d(ParkScene.W), sc.d(ParkScene.H));
            scene.draw(copy, sc);
        } finally {
            copy.dispose();
        }
    }
}
