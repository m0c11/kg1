///
package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.Graphics2D;

public class Bench {

    private final int x, y;

    public Bench(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        g.setColor(SceneColors.BROWN);

        g.fillRect(x + 8, y - 15, 8, 15);
        g.fillRect(x + 84, y - 15, 8, 15);

        g.fillRect(x, y - 25, 100, 8);

        g.fillRect(x + 5, y - 50, 90, 6);
        g.fillRect(x + 5, y - 40, 90, 6);
    }
}