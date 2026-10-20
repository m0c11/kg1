///
package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.Graphics2D;

public class Lamp {

    private final int x, y;

    public Lamp(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        g.setColor(SceneColors.DARK);

        g.fillRect(x - 3, y - 150, 6, 150);
        g.fillRect(x - 8, y - 15, 16, 15);

        g.fillPolygon(
                new int[]{x - 14, x + 14, x + 8, x - 8},
                new int[]{y - 170, y - 170, y - 185, y - 185},
                4
        );

        g.setColor(SceneColors.YELLOW);
        g.fillRect(x - 10, y - 170, 20, 20);
    }
}