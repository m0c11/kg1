package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;

public class Sun implements Drawable, Updatable {
    private final int cx, cy;
    private double angle;

    public Sun(int cx, int cy) {
        this.cx = cx;
        this.cy = cy;
    }

    @Override
    public void update(double dt) {
        angle = (angle + 0.65 * dt) % (2 * Math.PI);
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, cx, cy);
        g.setPaint(new RadialGradientPaint(0, 0, 92,
                new float[]{0, 1}, new Color[]{new Color(255, 247, 146, 205),
                new Color(255, 247, 146, 0)}));
        g.fillOval(-92, -92, 184, 184);
        g.setPaint(new GradientPaint(0, -40, new Color(0xFFF783), 0, 40, new Color(0xFFCA35)));
        g.fillOval(-40, -40, 80, 80);
        g.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(SceneColors.YELLOW);
        g.rotate(angle);
        int length = 65 + (int) (7 * Math.sin(angle * 6));
        for (int i = 0; i < 8; i++) {
            g.drawLine(52, 0, length, 0);
            g.rotate(Math.PI / 4);
        }
        g.dispose();
    }
}
