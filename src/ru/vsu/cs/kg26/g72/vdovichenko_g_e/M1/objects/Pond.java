package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

public class Pond implements Drawable, Updatable {

    private final int x, y, width, height;
    private double waveShift;

    public Pond(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isNear(int pointX, int pointY) {
        return pointX > x - 60
                && pointX < x + width + 60
                && pointY > y - 40
                && pointY < y + height + 20;
    }

    @Override
    public void update(double dt) {
        waveShift = (waveShift + 33 * dt) % (width + 60);
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.WATER);
        g.fillOval(0, 0, width, height);

        // Ограничиваем рисование волн границами эллипса
        g.clip(new Ellipse2D.Double(0, 0, width, height));
        g.setColor(SceneColors.WAVE);
        g.setStroke(new BasicStroke(4));

        for (int i = 0; i < 4; i++) {
            int waveX = (int) (-60
                    + (waveShift * (1 + i % 2) + i * 90)
                    % (width + 60));

            int waveY = 20 + i * 20;

            g.drawLine(waveX, waveY, waveX + 50, waveY);
        }
        g.dispose();
    }
}
