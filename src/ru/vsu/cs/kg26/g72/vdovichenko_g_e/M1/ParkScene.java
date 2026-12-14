package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects.*;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.ScreenConverter;
import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util.SizeInfo;
import java.awt.Point;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ParkScene implements Drawable, Updatable {

    public static final int W = 800;
    public static final int H = 600;
    public static final int HORIZON = 300;

    private static final int POND_Y = 320;
    private static final int POND_HEIGHT = 100;
    public static final int ANIMATION_HEIGHT = POND_Y + POND_HEIGHT;

    private static final int PATH_Y = 450;
    private static final int PATH_H = 40;

    private static final int FIRST_LAMP_X = 120;
    private static final int LAMP_STEP = 150;
    private static final int FLOWER_HALF_WIDTH = 13;
    private static final int FLOWER_HEIGHT = 38;

    private long layoutSeed;
    private final Random rnd = new Random();
    private final Sun sun = new Sun(710, 90);
    private Pond pond;
    private boolean night;

    // Между фоном и передним планом движутся облака, лучи солнца и блики на воде.
    private BufferedImage background;
    private BufferedImage foreground;

    private final List<Point> stars = new ArrayList<>();

    private final List<Cloud> clouds = new ArrayList<>();
    private final List<Mountain> mountains = new ArrayList<>();
    private final List<Tree> trees = new ArrayList<>();
    private final List<Bench> benches = new ArrayList<>();
    private final List<Lamp> lamps = new ArrayList<>();
    private final List<Flower> flowers = new ArrayList<>();

    public ParkScene() {
        randomize();
    }

    public SizeInfo getSize() {
        return SizeInfo.bySize(0, 0, W, H);
    }

    public ParkCounts getCounts() {
        return new ParkCounts(clouds.size(), mountains.size(), trees.size(),
                benches.size(), lamps.size(), flowers.size(), stars.size());
    }

    public void randomize() {
        layoutSeed = rnd.nextLong();
        pond = new Pond(50 + rnd.nextInt(350), POND_Y, 300, POND_HEIGHT);
        lamps.clear();
        clouds.clear();
        stars.clear();
        int cloudCount = 3 + rnd.nextInt(3);
        int treeCount = 3 + rnd.nextInt(3);
        int benchCount = 2 + rnd.nextInt(3);
        int flowerCount = 15 + rnd.nextInt(10);
        setCounts(new ParkCounts(cloudCount, 2, treeCount, benchCount, 3, flowerCount, 80));
    }

    public void setCounts(ParkCounts counts) {
        setCloudCount(counts.clouds());
        setStarCount(counts.stars());

        // Пока не выбран новый парк, повторяем ту же последовательность координат.
        Random layout = new Random(layoutSeed);
        List<SizeInfo> occupied = new ArrayList<>();
        placeMountains(counts.mountains(), layout);
        placeTrees(counts.trees(), layout, occupied);
        placeLamps(counts.lamps(), occupied);
        placeBenches(counts.benches(), layout, occupied);
        placeFlowers(counts.flowers(), layout, occupied);
        resetLayers();
    }

    private void setCloudCount(int count) {
        // Удаляем с конца, чтобы оставшиеся облака продолжили движение.
        while (clouds.size() > count) {
            clouds.remove(clouds.size() - 1);
        }
        while (clouds.size() < count) {
            int x = rnd.nextInt(W - Cloud.WIDTH);
            int y = 30 + rnd.nextInt(130);
            int speed = 33 * (1 + rnd.nextInt(2));
            clouds.add(new Cloud(x, y, speed));
        }
    }

    private void setStarCount(int count) {
        while (stars.size() > count) {
            stars.remove(stars.size() - 1);
        }
        while (stars.size() < count) {
            stars.add(new Point(rnd.nextInt(W), rnd.nextInt(HORIZON)));
        }
    }

    private void placeMountains(int count, Random layout) {
        mountains.clear();
        int[] peaks = {190, 545, 370, 675};
        // Вычисляем все четыре позиции, чтобы число гор не влияло на положение деревьев.
        for (int i = 0; i < peaks.length; i++) {
            int x = peaks[i] + layout.nextInt(41) - 20;
            if (i < count) {
                mountains.add(new Mountain(x, 170, 130));
            }
        }
    }

    private void placeTrees(int count, Random layout, List<SizeInfo> occupied) {
        trees.clear();
        List<Point> places = new ArrayList<>();
        // Из 15 позиций пруд занимает максимум 9. Для шести деревьев всегда есть место.
        for (int x = 45; x <= W - 45; x += 50) {
            int y = 330 + layout.nextInt(50);
            if (!pond.isNear(x, y)) {
                places.add(new Point(x, y));
            }
        }
        Collections.shuffle(places, layout);
        for (int i = 0; i < count; i++) {
            Point p = places.get(i);
            trees.add(new Tree(p.x, p.y));
            occupied.add(SizeInfo.bySize(p.x - 25, p.y - 140, 50, 145));
        }
    }

    private void placeLamps(int count, List<SizeInfo> occupied) {
        while (lamps.size() > count) {
            lamps.remove(lamps.size() - 1);
        }
        // Сначала три исходных фонаря, затем два дополнительных между ними.
        int[] columns = {0, 2, 4, 1, 3};
        for (int i = 0; i < count; i++) {
            int x = FIRST_LAMP_X + columns[i] * LAMP_STEP;
            int y = i % 2 == 0 ? PATH_Y : PATH_Y + PATH_H + 60;
            if (i == lamps.size()) {
                Lamp lamp = new Lamp(x, y);
                lamp.setOn(night);
                lamps.add(lamp);
            }
            occupied.add(SizeInfo.bySize(x - 18, y - 190, 36, 195));
        }
    }

    private void placeBenches(int count, Random layout, List<SizeInfo> occupied) {
        benches.clear();
        List<Point> places = new ArrayList<>();
        int margin = (LAMP_STEP - Bench.WIDTH) / 2;
        for (int i = 0; i < ParkCounts.MAX_LAMPS - 1; i++) {
            int x = FIRST_LAMP_X + i * LAMP_STEP + margin;
            places.add(new Point(x, PATH_Y - 5));
            places.add(new Point(x, PATH_Y + PATH_H + 50));
        }
        Collections.shuffle(places, layout);
        for (int i = 0; i < count; i++) {
            Point p = places.get(i);
            benches.add(new Bench(p.x, p.y));
            occupied.add(SizeInfo.bySize(p.x - 5, p.y - 52, Bench.WIDTH + 10, 58));
        }
    }

    private void placeFlowers(int count, Random layout, List<SizeInfo> occupied) {
        flowers.clear();
        List<Point> places = flowerPlaces(layout, occupied);
        for (Point p : places) {
            if (flowers.size() == count) {
                break;
            }
            SizeInfo area = flowerBounds(p.x, p.y);
            if (isFree(area, occupied)) {
                flowers.add(new Flower(p.x, p.y, layout.nextBoolean()));
                occupied.add(area);
            }
        }
    }

    private List<Point> flowerPlaces(Random layout, List<SizeInfo> occupied) {
        List<Point> places = new ArrayList<>();

        // Запасной ряд внизу гарантирует место для 30 цветов.
        int step = 2 * FLOWER_HALF_WIDTH;
        for (int i = 0; i < ParkCounts.MAX_FLOWERS; i++) {
            int x = 18 + i * step;
            int y = 581 + layout.nextInt(13);
            // Если цветок задевает скамейку или фонарь, опускаем его ниже.
            for (SizeInfo area : occupied) {
                if (flowerBounds(x, y).intersects(area)) {
                    y = (int) area.bottom() + FLOWER_HEIGHT;
                }
            }
            places.add(new Point(x, y));
        }

        // Остальные точки разбросаны на газоне с обеих сторон дорожки.
        for (int i = 0; i < 400; i++) {
            int x = 14 + layout.nextInt(W - 28);
            int y = 340 + layout.nextInt(200);
            boolean onPath = y > PATH_Y - 6 && y < PATH_Y + PATH_H + 40;
            if (!onPath && !pond.isNear(x, y)) {
                places.add(new Point(x, y));
            }
        }
        Collections.shuffle(places, layout);
        return places;
    }

    private SizeInfo flowerBounds(int x, int y) {
        return SizeInfo.byCorners(x - FLOWER_HALF_WIDTH, y - FLOWER_HEIGHT,
                x + FLOWER_HALF_WIDTH, y + 3);
    }

    private boolean isFree(SizeInfo area, List<SizeInfo> occupied) {
        for (SizeInfo other : occupied) {
            if (other.intersects(area)) {
                return false;
            }
        }
        return true;
    }

    public void toggleNight() {
        night = !night;
        resetLayers();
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
                foreground = null;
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

    private void resetLayers() {
        background = null;
        foreground = null;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        int x = sc.x(0);
        int y = sc.y(0);
        int width = sc.d(W);
        int height = sc.d(H);
        if (width <= 0 || height <= 0) {
            return;
        }
        prepareLayers(g, sc);
        g.drawImage(background, x, y, width, height, null);
        if (!night) {
            sun.draw(g, sc);
        }
        for (Cloud cloud : clouds) {
            cloud.draw(g, sc);
        }
        pond.drawWaves(g, sc);
        g.drawImage(foreground, x, y, width, height, null);
    }

    private void prepareLayers(Graphics2D screen, ScreenConverter sc) {
        // На экранах с масштабом 150% или 200% учитываем физические пиксели.
        double scale = screen.getTransform().getScaleX();
        int width = (int) Math.ceil(sc.d(W) * scale);
        int height = (int) Math.ceil(sc.d(H) * scale);
        if (background == null || background.getWidth() != width
                || background.getHeight() != height) {
            background = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = layerGraphics(background, sc, scale);
            drawSky(g, sc);
            drawGround(g, sc);
            pond.draw(g, sc);
            g.dispose();
            foreground = null;
        }
        if (foreground == null) {
            foreground = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB_PRE);
            Graphics2D g = layerGraphics(foreground, sc, scale);
            drawForeground(g, sc);
            g.dispose();
        }
    }

    private Graphics2D layerGraphics(BufferedImage layer, ScreenConverter sc, double scale) {
        Graphics2D g = layer.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.scale(scale, scale);
        // Поля по краям окна не входят в изображение парка.
        g.translate(-sc.x(0), -sc.y(0));
        return g;
    }

    private void drawForeground(Graphics2D g, ScreenConverter sc) {
        for (Mountain mountain : mountains) {
            mountain.draw(g, sc);
        }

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
