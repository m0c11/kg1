///
package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.Graphics2D;

public class Tree {

    private final int x, y;

    public Tree(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        g.setColor(SceneColors.BROWN);
        g.fillRect(x - 8, y - 60, 16, 60);

        g.setColor(SceneColors.DARK_GREEN);
        g.fillOval(x - 40, y - 140, 80, 80);
    }
}