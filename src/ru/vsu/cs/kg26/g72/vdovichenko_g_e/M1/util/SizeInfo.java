package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util;

public class SizeInfo {
    private final double x, y, w, h;

    private SizeInfo(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public static SizeInfo bySize(double x, double y, double w, double h) {
        return new SizeInfo(x, y, w, h);
    }

    public static SizeInfo byCorners(double x1, double y1, double x2, double y2) {
        return new SizeInfo(Math.min(x1, x2), Math.min(y1, y2),
                Math.abs(x2 - x1), Math.abs(y2 - y1));
    }

    public double left() { return x; }
    public double top() { return y; }
    public double right() { return x + w; }
    public double bottom() { return y + h; }
    public double width() { return w; }
    public double height() { return h; }

    public boolean intersects(SizeInfo other) {
        return left() < other.right() && right() > other.left()
                && top() < other.bottom() && bottom() > other.top();
    }
}
