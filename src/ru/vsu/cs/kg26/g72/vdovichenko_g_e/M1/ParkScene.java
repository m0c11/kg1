package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects.*;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParkScene {

    public static final int W = 800;
    public static final int H = 600;
    public static final int HORIZON = 300;

    private static final int PATH_Y = 450;
    private static final int PATH_H = 40;

    private final Random rnd = new Random();
    private final Sun sun = new Sun(710, 90);
    private Pond pond;

    private final List<Cloud> clouds = new ArrayList<>();
    private final List<Mountain> mountains = new ArrayList<>();
    private final List<Tree> trees = new ArrayList<>();
    private final List<Bench> benches = new ArrayList<>();
    private final List<Lamp> lamps = new ArrayList<>();
    private final List<Flower> flowers = new ArrayList<>();

    public ParkScene() {
        generate();
    }

    private void generate() {
        pond = new Pond(50 + rnd.nextInt(350), 320, 300, 100);

        int n = 3 + rnd.nextInt(3);
        for (int i = 0; i < n; i++) {
            int x = rnd.nextInt(W);
            int y = 30 + rnd.nextInt(130);
            int speed = 1 + rnd.nextInt(2);
            clouds.add(new Cloud(x, y, speed));
        }

        mountains.add(new Mountain(150 + rnd.nextInt(200), 170, 130));
        mountains.add(new Mountain(450 + rnd.nextInt(250), 170, 130));

        n = 3 + rnd.nextInt(3);
        for (int i = 0; i < n; i++) {
            int x, y;
            do {
                x = rnd.nextInt(W);
                y = 330 + rnd.nextInt(50);
            } while (pond.isNear(x, y));

            trees.add(new Tree(x, y));
        }

        n = 2 + rnd.nextInt(3);
        for (int i = 0; i < n; i++) {
            int x = 20 + rnd.nextInt(680);
            int y;

            if (rnd.nextBoolean()) {
                y = PATH_Y - 5;
            } else {
                y = PATH_Y + PATH_H + 50;
            }

            benches.add(new Bench(x, y));
        }

        for (int i = 0; i < 3; i++) {
            int x = 80 + i * 260 + rnd.nextInt(100);
            int y;

            if (i % 2 == 0) {
                y = PATH_Y;
            } else {
                y = PATH_Y + PATH_H + 60;
            }

            lamps.add(new Lamp(x, y));
        }

        n = 15 + rnd.nextInt(10);
        for (int i = 0; i < n; i++) {
            int x, y;

            do {
                x = rnd.nextInt(W);
                y = 340 + rnd.nextInt(240);
            } while (pond.isNear(x, y)
                    || (y > PATH_Y - 20 && y < PATH_Y + PATH_H + 10));

            flowers.add(new Flower(x, y, rnd.nextBoolean()));
        }
    }

    public void update() {
        sun.update();
        pond.update();

        for (Cloud cloud : clouds) {
            cloud.update();
        }
    }

    public void draw(Graphics2D g) {
        g.setColor(SceneColors.SKY);
        g.fillRect(0, 0, W, H);

        sun.draw(g);

        for (Cloud cloud : clouds) {
            cloud.draw(g);
        }

        for (Mountain mountain : mountains) {
            mountain.draw(g);
        }

        g.setColor(SceneColors.GRASS);
        g.fillRect(0, HORIZON, W, H - HORIZON);

        pond.draw(g);

        g.setColor(SceneColors.PATH);
        g.fillRect(0, PATH_Y, W, PATH_H);

        for (Tree tree : trees) {
            tree.draw(g);
        }

        for (Bench bench : benches) {
            bench.draw(g);
        }

        for (Lamp lamp : lamps) {
            lamp.draw(g);
        }

        for (Flower flower : flowers) {
            flower.draw(g);
        }
    }
}