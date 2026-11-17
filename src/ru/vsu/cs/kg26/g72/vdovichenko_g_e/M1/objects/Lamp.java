package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;

public class Lamp implements Drawable {
    private final int x, y;

    public Lamp(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.SHADOW);
        g.fillOval(-20, -4, 35, 9);
        g.setColor(SceneColors.DARK);
        g.fillRect(-3, -150, 6, 150);
        g.fillRoundRect(-8, -15, 16, 15, 4, 4);
        g.fillRect(-11, -3, 22, 3);
        g.fillRoundRect(-12, -172, 24, 25, 4, 4);
        g.fillPolygon(new int[]{-15, 15, 6, -6}, new int[]{-170, -170, -183, -183}, 4);
        g.fillOval(-3, -188, 6, 7);
        g.setColor(SceneColors.GRAY);
        g.drawLine(1, -143, 1, -18);
        g.setColor(SceneColors.YELLOW);
        g.fillRect(-9, -169, 18, 19);
        g.setColor(SceneColors.DARK);
        g.drawLine(0, -169, 0, -150);
        g.dispose();
    }
}
