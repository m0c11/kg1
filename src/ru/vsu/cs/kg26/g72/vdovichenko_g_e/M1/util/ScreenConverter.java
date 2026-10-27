package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util;

import java.awt.Graphics2D;

public interface ScreenConverter {
    int x(double x);
    int y(double y);
    int d(double distance);

    Graphics2D localGraphics(Graphics2D g, double x, double y);
}
