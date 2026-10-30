package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.Graphics2D;

public class Tree implements Drawable {

    private final int x, y;

    public Tree(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.BROWN);
        g.fillRect(-8, -60, 16, 60);

        g.setColor(SceneColors.DARK_GREEN);
        g.fillOval(-40, -140, 80, 80);
        g.dispose();
    }
}
