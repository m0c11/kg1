package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.Graphics2D;

public class Bench implements Drawable {

    private final int x, y;

    public Bench(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.BROWN);

        g.fillRect(8, -15, 8, 15);
        g.fillRect(84, -15, 8, 15);

        g.fillRect(0, -25, 100, 8);

        g.fillRect(5, -50, 90, 6);
        g.fillRect(5, -40, 90, 6);
        g.dispose();
    }
}
