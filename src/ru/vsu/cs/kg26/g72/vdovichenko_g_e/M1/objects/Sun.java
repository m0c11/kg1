package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.BasicStroke;
import java.awt.Graphics2D;

public class Sun implements Drawable, Updatable {

    private final int cx, cy;
    private double angle = 0;

    public Sun(int cx, int cy) {
        this.cx = cx;
        this.cy = cy;
    }

    @Override
    public void update(double dt) {
        angle = (angle + 0.65 * dt) % (2 * Math.PI);
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, cx, cy);
        g.setColor(SceneColors.YELLOW);
        g.fillOval(-40, -40, 80, 80);
        g.setStroke(new BasicStroke(6));

        for (int i = 0; i < 8; i++) {
            double a = angle + i * Math.PI / 4;
            int len = 60 + (int) (15 * Math.sin(angle * 6));

            g.drawLine(
                    (int) (Math.cos(a) * 55),
                    (int) (Math.sin(a) * 55),
                    (int) (Math.cos(a) * len),
                    (int) (Math.sin(a) * len)
            );
        }
        g.dispose();
    }
}
