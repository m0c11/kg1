package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;
import java.awt.geom.Path2D;

public class Flower implements Drawable {
    private final int x, y;
    private final boolean red;

    public Flower(int x, int y, boolean red) {
        this.x = x;
        this.y = y;
        this.red = red;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.SHADOW);
        g.fillOval(-9, -2, 17, 5);
        g.setStroke(new BasicStroke(2.5f));
        g.setColor(SceneColors.DARK_GREEN);
        g.drawLine(0, 0, 0, -25);
        Path2D leaves = new Path2D.Double();
        leaves.moveTo(0, -3);
        leaves.quadTo(-10, -3, -11, -13);
        leaves.quadTo(-2, -13, 0, -3);
        leaves.moveTo(0, -7);
        leaves.quadTo(10, -7, 11, -17);
        leaves.quadTo(1, -17, 0, -7);
        g.fill(leaves);

        if (red) {
            g.setColor(new Color(0xE23342));
            g.fillOval(-8, -35, 16, 17);
            g.setColor(new Color(0xFF6655));
            g.fillOval(-5, -36, 12, 14);
            g.setColor(new Color(0xFFB098));
            g.fillOval(0, -34, 4, 5);
        } else {
            g.translate(0, -27);
            g.setColor(Color.WHITE);
            for (int i = 0; i < 6; i++) {
                g.fillOval(-4, -10, 8, 11);
                g.rotate(Math.PI / 3);
            }
            g.setColor(new Color(0xFFBB23));
            g.fillOval(-4, -4, 8, 8);
        }
        g.dispose();
    }
}
