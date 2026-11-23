package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.SizeInfo;
import java.awt.Point;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParkScene implements Drawable, Updatable {

    public static final int W = 800;
    public static final int H = 600;
    public static final int HORIZON = 300;

    private static final int PATH_Y = 450;
    private static final int PATH_H = 40;

    private final Random rnd = new Random();
    private final Sun sun = new Sun(710, 90);
    private Pond pond;
    private boolean night;
    private final List<Point> stars = new ArrayList<>();

    private final List<Cloud> clouds = new ArrayList<>();
    private final List<Mountain> mountains = new ArrayList<>();
    private final List<Tree> trees = new ArrayList<>();
    private final List<Bench> benches = new ArrayList<>();
    private final List<Lamp> lamps = new ArrayList<>();
    private final List<Flower> flowers = new ArrayList<>();

    public ParkScene() {
        generate();
        for (int i = 0; i < 80; i++) {
            stars.add(new Point(rnd.nextInt(W), rnd.nextInt(HORIZON)));
        }
    }

    public SizeInfo getSize() {
        return SizeInfo.bySize(0, 0, W, H);
    }

    private void generate() {
        pond = new Pond(50 + rnd.nextInt(350), 320, 300, 100);

        int n = 3 + rnd.nextInt(3);
        for (int i = 0; i < n; i++) {
            int x = rnd.nextInt(W);
            int y = 30 + rnd.nextInt(130);
            int speed = (1 + rnd.nextInt(2)) * 33;
            clouds.add(new Cloud(x, y, speed));
        }

        mountains.add(new Mountain(150 + rnd.nextInt(200), 170, 130));
        mountains.add(new Mountain(450 + rnd.nextInt(250), 170, 130));

        List<SizeInfo> occupied = new ArrayList<>();
        n = 3 + rnd.nextInt(3);
        for (int attempt = 0; attempt < 100 && trees.size() < n; attempt++) {
            int x = rnd.nextInt(W);
            int y = 330 + rnd.nextInt(50);
            if (x >= 40 && x <= W - 40 && !pond.isNear(x, y)
                    && reserve(occupied, SizeInfo.bySize(x - 25, y - 140, 50, 145))) {
                trees.add(new Tree(x, y));
            }
        }

        // Фонари стоят с двух сторон дорожки. Оставляем место вокруг столбов.
        for (int i = 0; i < 3; i++) {
            int x = 80 + i * 260 + rnd.nextInt(100);
            int y = i % 2 == 0 ? PATH_Y : PATH_Y + PATH_H + 60;
            lamps.add(new Lamp(x, y));
            occupied.add(SizeInfo.bySize(x - 18, y - 190, 36, 195));
        }

        n = 2 + rnd.nextInt(3);
        for (int attempt = 0; attempt < 100 && benches.size() < n; attempt++) {
            int x = 20 + rnd.nextInt(680);
            int y = rnd.nextBoolean() ? PATH_Y - 5 : PATH_Y + PATH_H + 50;
            if (reserve(occupied, SizeInfo.bySize(x - 5, y - 52, 110, 58))) {
                benches.add(new Bench(x, y));
            }
        }

        n = 15 + rnd.nextInt(10);
        for (int attempt = 0; attempt < 500 && flowers.size() < n; attempt++) {
            int x = 14 + rnd.nextInt(W - 28);
            int y = 340 + rnd.nextInt(250);
            if (pond.isNear(x, y) || (y > PATH_Y - 6 && y < PATH_Y + PATH_H + 40)) {
                continue;
            }
            if (reserve(occupied, SizeInfo.byCorners(x - 13, y - 38, x + 13, y + 3))) {
                flowers.add(new Flower(x, y, rnd.nextBoolean()));
            }
        }
    }

    private boolean reserve(List<SizeInfo> occupied, SizeInfo area) {
        for (SizeInfo other : occupied) {
            if (other.intersects(area)) {
                return false;
            }
        }
        occupied.add(area);
        return true;
    }

    public void toggleNight() {
        night = !night;
        for (Lamp lamp : lamps) {
            lamp.setOn(night);
        }
    }

    public void handleClick(int mouseX, int mouseY, ScreenConverter sc) {
        if (sun.contains(mouseX, mouseY, sc)) {
            toggleNight();
            return;
        }
        for (Lamp lamp : lamps) {
            if (lamp.contains(mouseX, mouseY, sc)) {
                lamp.toggle();
                return;
            }
        }
    }

    @Override
    public void update(double dt) {
        sun.update(dt);
        pond.update(dt);

        for (Cloud cloud : clouds) {
            cloud.update(dt);
        }
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawSky(g, sc);
        if (!night) {
            sun.draw(g, sc);
        }
        for (Cloud cloud : clouds) {
            cloud.draw(g, sc);
        }

        for (Mountain mountain : mountains) {
            mountain.draw(g, sc);
        }

        drawGround(g, sc);
        pond.draw(g, sc);

        for (Tree tree : trees) {
            tree.draw(g, sc);
        }

        for (Bench bench : benches) {
            bench.draw(g, sc);
        }

        for (Flower flower : flowers) {
            flower.draw(g, sc);
        }

        // Лунный свет и фонари остаются яркими поверх ночной тонировки.
        if (night) {
            g.setColor(new Color(10, 19, 63, 154));
            g.fillRect(sc.x(0), sc.y(0), sc.d(W), sc.d(H));
            sun.drawMoon(g, sc);
        }
        for (Lamp lamp : lamps) {
            lamp.draw(g, sc);
        }
    }

    private void drawSky(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, 0, 0);
        Color top = night ? new Color(0x17296A) : SceneColors.SKY;
        Color horizon = night ? new Color(0xA585D1) : new Color(0xBEEFFF);
        g.setPaint(new GradientPaint(0, 0, top, 0, HORIZON, horizon));
        g.fillRect(0, 0, W, H);
        if (night) {
            g.setColor(Color.WHITE);
            for (int i = 0; i < stars.size(); i++) {
                Point star = stars.get(i);
                int size = i % 4 == 0 ? 3 : 2;
                g.fillOval(star.x, star.y, size, size);
            }
        }
        g.dispose();
    }

    private void drawGround(Graphics2D screen, ScreenConverter sc) {
        Graphics2D g = sc.localGraphics(screen, 0, 0);
        g.setPaint(new GradientPaint(0, HORIZON, new Color(0x84D56C), 0, H, SceneColors.GRASS));
        g.fillRect(0, HORIZON, W, H - HORIZON);
        g.setColor(new Color(0xD8AC5D));
        g.fillRect(0, PATH_Y - 2, W, PATH_H + 5);
        g.setColor(SceneColors.PATH);
        g.fillRect(0, PATH_Y, W, PATH_H);
        g.setColor(new Color(0xFFF0AB));
        g.fillRect(0, PATH_Y, W, 3);
        g.setColor(new Color(190, 130, 59, 85));
        for (int x = 40; x < W; x += 80) {
            g.drawLine(x, PATH_Y, x - 10, PATH_Y + PATH_H);
        }
        g.dispose();
    }
}
