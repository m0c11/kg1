///
package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;

public class Flower {

    private final int x, y;
    private final boolean red;

    public Flower(int x, int y, boolean red) {
        this.x = x;
        this.y = y;
        this.red = red;
    }

    public void draw(Graphics2D g) {
        g.setStroke(new BasicStroke(4));

        g.setColor(SceneColors.DARK_GREEN);
        g.drawLine(x, y, x, y - 20);
        g.drawLine(x, y, x - 8, y - 8);
        g.drawLine(x, y, x + 8, y - 8);

        if (red) {
            g.setColor(Color.RED);
            g.fillOval(x - 7, y - 35, 14, 18);
        } else {
            g.setColor(Color.WHITE);
            g.fillOval(x - 9, y - 37, 18, 18);

            g.setColor(SceneColors.YELLOW);
            g.fillOval(x - 4, y - 32, 8, 8);
        }
    }
}