package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.QuadCurve2D;

public class Pond implements Drawable, Updatable {
    private final int x, y, width, height;
    private static final int WAVE_WIDTH = 60;
    private static final int WAVE_COUNT = 7;
    private double waveShift;

    public Pond(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isNear(int pointX, int pointY) {
        return pointX > x - 60 && pointX < x + width + 60
                && pointY > y - 40 && pointY < y + height + 20;
    }

    @Override
    public void update(double dt) {
        waveShift = (waveShift + 33 * dt) % (width + WAVE_WIDTH);
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.DARK_GREEN);
        g.fillOval(-3, -4, width + 6, height + 5);
        g.setColor(new Color(0x9FE59A));
        g.fillArc(-3, 0, width + 6, height + 4, 180, 180);
        g.setPaint(new GradientPaint(0, 0, SceneColors.WATER, 0, height, SceneColors.WAVE));
        g.fillOval(0, 0, width, height);

        g.dispose();
    }

    public void drawWaves(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        // Блики движутся с двумя скоростями и не выходят за берег.
        g.clip(new Ellipse2D.Double(0, 0, width, height));
        g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        double rowHeight = (double) height / (WAVE_COUNT + 1);
        for (int i = 0; i < WAVE_COUNT; i++) {
            boolean fast = i % 2 == 1;
            double shift = fast ? 2 * waveShift : waveShift;
            // После правого берега блик снова появляется слева.
            double left = (shift + i * 95) % (width + WAVE_WIDTH) - WAVE_WIDTH;
            double top = (i + 1) * rowHeight;
            int alpha = fast ? 115 : 190;
            g.setColor(new Color(213, 252, 255, alpha));
            g.draw(new QuadCurve2D.Double(left, top, left + 20, top + 4, left + 40, top));
            g.draw(new QuadCurve2D.Double(left + 47, top, left + 52, top - 1, left + 57, top));
        }
        g.dispose();
    }
}
