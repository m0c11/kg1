///
package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import java.awt.Color;
import java.awt.Graphics2D;

public class Cloud {

    private int x;
    private final int y, speed;

    public Cloud(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public void update() {
        x += speed;

        if (x > ParkScene.W + 100) {
            x = -150;
        }
    }

    public void draw(Graphics2D g) {
        g.setColor(Color.WHITE);

        g.fillOval(x, y + 10, 90, 50);
        g.fillOval(x + 35, y - 15, 80, 70);
        g.fillOval(x + 50, y + 10, 100, 50);
    }
}