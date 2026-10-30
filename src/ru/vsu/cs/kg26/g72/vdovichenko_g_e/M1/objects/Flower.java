package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.BasicStroke;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.Color;
import java.awt.Graphics2D;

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
        g.setStroke(new BasicStroke(4));

        g.setColor(SceneColors.DARK_GREEN);
        g.drawLine(0, 0, 0, -20);
        g.drawLine(0, 0, -8, -8);
        g.drawLine(0, 0, 8, -8);

        if (red) {
            g.setColor(Color.RED);
            g.fillOval(-7, -35, 14, 18);
        } else {
            g.setColor(Color.WHITE);
            g.fillOval(-9, -37, 18, 18);

            g.setColor(SceneColors.YELLOW);
            g.fillOval(-4, -32, 8, 8);
        }
        g.dispose();
    }
}
