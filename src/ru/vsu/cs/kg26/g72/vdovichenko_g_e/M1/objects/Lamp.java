package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import java.awt.*;

public class Lamp implements Drawable {
    private final int x, y;
    private boolean on;

    public Lamp(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    public void toggle() {
        on = !on;
    }

    public boolean contains(int mouseX, int mouseY, ScreenConverter sc) {
        if (mouseY < sc.y(y - 190) || mouseY > sc.y(y)) {
            return false;
        }
        // У плафона область нажатия шире, чем у столба.
        int halfWidth = 10;
        if (mouseY <= sc.y(y - 145)) {
            halfWidth = 18;
        }
        int dx = Math.abs(mouseX - sc.x(x));
        return dx <= sc.d(halfWidth);
    }

    private void drawLight(Graphics2D g) {
        g.setPaint(new RadialGradientPaint(0, -160, 94, new float[]{0, 0.3f, 1},
                new Color[]{new Color(255, 237, 127, 240), new Color(255, 187, 83, 120),
                        new Color(255, 177, 64, 0)}));
        g.fillOval(-94, -254, 188, 188);

        // Масштабируем круговой градиент, чтобы получить пятно света на земле.
        Graphics2D ground = (Graphics2D) g.create();
        ground.scale(1, 0.24);
        ground.setPaint(new RadialGradientPaint(0, 0, 86, new float[]{0, 1},
                new Color[]{new Color(255, 217, 101, 140), new Color(255, 217, 101, 0)}));
        ground.fillOval(-86, -86, 172, 172);
        ground.dispose();
    }

    @Override
    public void draw(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, x, y);
        if (on) {
            drawLight(g);
        }
        g.setColor(SceneColors.SHADOW);
        g.fillOval(-20, -4, 35, 9);
        g.setColor(SceneColors.DARK);
        g.fillRect(-3, -150, 6, 150);
        g.fillRoundRect(-8, -15, 16, 15, 4, 4);
        g.fillRect(-11, -3, 22, 3);
        g.fillRoundRect(-12, -172, 24, 25, 4, 4);
        g.fillPolygon(new int[]{-15, 15, 6, -6}, new int[]{-170, -170, -183, -183}, 4);
        g.fillOval(-3, -188, 6, 7);
        g.setColor(SceneColors.GRAY);
        g.drawLine(1, -143, 1, -18);
        g.setColor(on ? new Color(0xFFFAB5) : new Color(0x9AB6CD));
        g.fillRect(-9, -169, 18, 19);
        g.setColor(SceneColors.DARK);
        g.drawLine(0, -169, 0, -150);
        g.dispose();
    }
}
