package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.GradientPaint;

public class Cloud implements Drawable, Updatable {

    public static final int WIDTH = 150;

    private double x;
    private final int y, speed;

    public Cloud(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    @Override
    public void update(double dt) {
        x += speed * dt;

        if (x > ParkScene.W + 100) {
            x = -WIDTH;
        }
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        g.setPaint(new GradientPaint(0, 15, Color.WHITE,
                0, 60, new Color(0xD7F2FF)));

        g.fillOval(0, 10, 90, 50);
        g.fillOval(35, -15, 80, 70);
        g.fillOval(50, 10, 100, 50);
        g.dispose();
    }
}
