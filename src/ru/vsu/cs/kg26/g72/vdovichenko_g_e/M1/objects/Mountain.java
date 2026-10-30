package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.Color;
import java.awt.Graphics2D;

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

        g.fillPolygon(
                new int[]{-half, 0, half},
                new int[]{height, 0, height},
                3
        );

        int h4 = height / 4;

        g.setColor(Color.WHITE);

        g.fillPolygon(
                new int[]{-half / 4, 0, half / 4},
                new int[]{h4, 0, h4},
                3
        );
        g.dispose();
    }
}
