package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.Graphics2D;

public class Lamp implements Drawable {

    private final int x, y;

    public Lamp(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.DARK);

        g.fillRect(-3, -150, 6, 150);
        g.fillRect(-8, -15, 16, 15);

        g.fillPolygon(
                new int[]{-14, 14, 8, -8},
                new int[]{-170, -170, -185, -185},
                4
        );

        g.setColor(SceneColors.YELLOW);
        g.fillRect(-10, -170, 20, 20);
        g.dispose();
    }
}
