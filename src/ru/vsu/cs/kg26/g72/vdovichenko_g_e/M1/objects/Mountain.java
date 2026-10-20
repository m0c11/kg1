package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.Color;
import java.awt.Graphics2D;

public class Mountain {

    private final int x, top, half;

    public Mountain(int x, int top, int half) {
        this.x = x;
        this.top = top;
        this.half = half;
    }

    public void draw(Graphics2D g) {
        g.setColor(SceneColors.GRAY);

        g.fillPolygon(
                new int[]{x - half, x, x + half},
                new int[]{ParkScene.HORIZON, top, ParkScene.HORIZON},
                3
        );

        int h4 = (ParkScene.HORIZON - top) / 4;

        g.setColor(Color.WHITE);

        g.fillPolygon(
                new int[]{x - half / 4, x, x + half / 4},
                new int[]{top + h4, top, top + h4},
                3
        );
    }
}