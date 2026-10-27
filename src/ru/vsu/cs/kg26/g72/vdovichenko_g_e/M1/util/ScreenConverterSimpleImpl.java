package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util;

import java.awt.Graphics2D;

public class ScreenConverterSimpleImpl implements ScreenConverter {
    private final double scale;
    private final int offsetX, offsetY;

    public ScreenConverterSimpleImpl(SizeInfo world, int width, int height) {
        scale = Math.min(width / world.width(), height / world.height());
        offsetX = (width - d(world.width())) / 2 - d(world.left());
        offsetY = (height - d(world.height())) / 2 - d(world.top());
    }

    @Override
    public int x(double x) {
        return offsetX + d(x);
    }

    @Override
    public int y(double y) {
        return offsetY + d(y);
    }

    @Override
    public int d(double distance) {
        return (int) (distance * scale);
    }

    // В локальных координатах вместе с объектом масштабируются и толщина линий, и градиенты.
    @Override
    public Graphics2D localGraphics(Graphics2D g, double x, double y) {
        Graphics2D copy = (Graphics2D) g.create();
        copy.translate(offsetX + x * scale, offsetY + y * scale);
        copy.scale(scale, scale);
        return copy;
    }
}
