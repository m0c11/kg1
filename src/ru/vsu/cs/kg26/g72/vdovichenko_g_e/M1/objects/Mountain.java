package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;

public class Mountain implements Drawable {
    private final int x, top, half;

    public Mountain(int x, int top, int half) {
        this.x = x;
        this.top = top;
        this.half = half;
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, top);
        int height = ParkScene.HORIZON - top;
        g.setColor(SceneColors.GRAY);
        g.fillPolygon(new int[]{-half, 0, half}, new int[]{height, 0, height}, 3);
        g.setColor(new Color(0x9FB6CF));
        g.fillPolygon(new int[]{0, half, half / 5, 0, half / 9},
                new int[]{0, height, height, height * 2 / 3, height / 2}, 5);

        int h = height / 4;
        int w = half / 4;
        g.setColor(Color.WHITE);
        g.fillPolygon(new int[]{-w, 0, w, w / 3, 0, -w / 3},
                new int[]{h, 0, h, h * 3 / 4, h + h / 5, h * 4 / 5}, 6);
        g.dispose();
    }
}
