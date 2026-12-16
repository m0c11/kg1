package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DrawPanel extends JPanel {
    private final ParkScene scene;
    private final UpdateManager updates;
    private boolean showHelp;

    public DrawPanel(ParkScene scene) {
        this.scene = scene;
        setPreferredSize(new Dimension(ParkScene.W, ParkScene.H));
        setBackground(SceneColors.DARK);
        updates = new UpdateManager(dt -> {
            scene.update(dt);
            // Ниже пруда движения нет. При клике или смене настроек обновляем всё окно.
            ScreenConverter sc = converter();
            repaint(sc.x(0), sc.y(0), sc.d(ParkScene.W), sc.d(ParkScene.ANIMATION_HEIGHT) + 1);
        });
        setupKeyboard();
        setupMouse();
    }

    private void setupKeyboard() {
        registerKeyboardAction(e -> updates.togglePause(),
                KeyStroke.getKeyStroke("SPACE"), WHEN_IN_FOCUSED_WINDOW);
        registerKeyboardAction(e -> {
            scene.toggleNight();
            repaint();
        }, KeyStroke.getKeyStroke("N"), WHEN_IN_FOCUSED_WINDOW);
        registerKeyboardAction(e -> {
            showHelp = !showHelp;
            repaint();
        }, KeyStroke.getKeyStroke("F1"), WHEN_IN_FOCUSED_WINDOW);
        registerKeyboardAction(e -> {
            CountsPanel.showDialog(this, scene);
            repaint();
        }, KeyStroke.getKeyStroke("F2"), WHEN_IN_FOCUSED_WINDOW);
    }

    private void setupMouse() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e) && getWidth() > 0 && getHeight() > 0) {
                    scene.handleClick(e.getX(), e.getY(), converter());
                    repaint();
                }
            }
        });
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
            if (showHelp) {
                drawHelp(copy, sc);
            }
        } finally {
            copy.dispose();
        }
    }

    private void drawHelp(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, 15, 15);
        g.setColor(new Color(12, 30, 59, 220));
        g.fillRoundRect(0, 0, 388, 125, 18, 18);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        g.setColor(Color.WHITE);
        g.drawString("N или клик по светилу — день / ночь", 14, 23);
        g.drawString("Клик по фонарю — вкл. / выкл. свет", 14, 46);
        g.drawString("Пробел — пауза / продолжение", 14, 69);
        g.drawString("F2 — количество объектов", 14, 92);
        g.drawString("F1 — скрыть подсказку", 14, 115);
        g.dispose();
    }
}
