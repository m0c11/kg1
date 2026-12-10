package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;

public class Bench implements Drawable {
    public static final int WIDTH = 100;
    private static final int[] LEG_POSITIONS = {9, 85};

    private final int x, y;

    public Bench(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.SHADOW);
        g.fillOval(-6, -5, 110, 10);
        g.setColor(SceneColors.DARK);
        for (int leg : LEG_POSITIONS) {
            g.fillRoundRect(leg, -49, 6, 49, 3, 3);
            g.fillRoundRect(leg - 2, -4, 10, 4, 3, 3);
        }
        drawPlank(g, 5, -50, 90);
        drawPlank(g, 5, -39, 90);
        drawPlank(g, 0, -25, WIDTH);
        g.dispose();
    }

    private void drawPlank(Graphics2D g, int left, int top, int width) {
        g.setColor(SceneColors.BROWN);
        g.fillRoundRect(left, top, width, 9, 4, 4);
        g.setColor(new Color(0xC7743E));
        g.fillRoundRect(left, top, width, 6, 4, 4);
        g.setColor(new Color(0xFFBA6A));
        g.drawLine(left + 2, top + 1, left + width - 3, top + 1);
        g.setColor(SceneColors.DARK);
        g.fillOval(11, top + 3, 2, 2);
        g.fillOval(87, top + 3, 2, 2);
    }
}
