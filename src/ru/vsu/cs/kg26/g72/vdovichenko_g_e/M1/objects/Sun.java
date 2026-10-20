package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.BasicStroke;
import java.awt.Graphics2D;

public class Sun {

    private final int cx, cy;
    private double angle = 0;

    public Sun(int cx, int cy) {
        this.cx = cx;
        this.cy = cy;
    }

    public void update() {
        angle += 0.02;
    }

    public void draw(Graphics2D g) {
        Graphics2D copy = (Graphics2D) g.create();

        copy.setColor(SceneColors.YELLOW);
        copy.fillOval(cx - 40, cy - 40, 80, 80);
        copy.setStroke(new BasicStroke(6));

        for (int i = 0; i < 8; i++) {
            double a = angle + i * Math.PI / 4;
            int len = 60 + (int) (15 * Math.sin(angle * 6));

            copy.drawLine(
                    (int) (cx + Math.cos(a) * 55),
                    (int) (cy + Math.sin(a) * 55),
                    (int) (cx + Math.cos(a) * len),
                    (int) (cy + Math.sin(a) * len)
            );
        }

        copy.dispose();
    }
}