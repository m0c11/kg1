package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;

public class Tree implements Drawable {
    private final int x, y;

    public Tree(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setColor(SceneColors.SHADOW);
        g.fillOval(-32, -6, 55, 13);
        g.setColor(SceneColors.BROWN);
        g.fillRoundRect(-8, -79, 16, 80, 5, 5);
        g.setColor(new Color(0xB96939));
        g.fillRect(2, -60, 4, 57);

        g.setColor(SceneColors.DARK_GREEN);
        g.fillOval(-40, -140, 80, 80);
        g.setColor(new Color(0x16A451));
        g.fillOval(-32, -140, 72, 71);
        g.setColor(new Color(0x41BC60));
        g.fillOval(-18, -136, 49, 37);
        g.setColor(new Color(0x85D765));
        g.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawArc(-12, -130, 37, 32, 30, 55);
        g.dispose();
    }
}
