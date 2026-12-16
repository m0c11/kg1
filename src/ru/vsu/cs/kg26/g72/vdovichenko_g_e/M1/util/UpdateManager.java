package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.util;

import ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1.objects.Updatable;
import javax.swing.Timer;

public class UpdateManager {
    private static final int FRAME_DELAY_MS = 16;
    private final Timer timer;
    private long lastTime;

    public UpdateManager(Updatable target) {
        timer = new Timer(FRAME_DELAY_MS, e -> {
            long now = System.nanoTime();
            double dt = (now - lastTime) / 1_000_000_000.0;
            lastTime = now;
            target.update(dt);
        });
    }

    public void start() {
        lastTime = System.nanoTime();
        timer.start();
    }

    public void stop() {
        timer.stop();
    }

    public void togglePause() {
        if (timer.isRunning()) {
            stop();
        } else {
            start();
        }
    }
}
